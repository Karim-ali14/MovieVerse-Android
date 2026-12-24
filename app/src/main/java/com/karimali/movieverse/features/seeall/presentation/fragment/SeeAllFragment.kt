package com.karimali.movieverse.features.seeall.presentation.fragment

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.paging.LoadState
import androidx.recyclerview.widget.GridLayoutManager
import com.karimali.movieverse.R
import com.karimali.movieverse.core.common.utils.Constants.SPAN_COUNT
import com.karimali.movieverse.core.presentation.base.BaseFragment
import com.karimali.movieverse.core.presentation.base.BindingStrategy
import com.karimali.movieverse.core.presentation.paging.MoviesLoadStateAdapter
import com.karimali.movieverse.core.ui.asMessage
import com.karimali.movieverse.core.ui.toDomainError
import com.karimali.movieverse.databinding.FragmentSeeAllBinding
import com.karimali.movieverse.features.movies.domain.entities.Movie
import com.karimali.movieverse.features.movies.presentation.adapter.MoviesGridAdapter
import com.karimali.movieverse.features.movies.presentation.mapper.titleRes
import com.karimali.movieverse.features.seeall.presentation.viewmodel.SeeAllViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SeeAllFragment : BaseFragment<FragmentSeeAllBinding>(
    strategy = BindingStrategy.Bind(
        bind = FragmentSeeAllBinding::bind,
        layoutId = R.layout.fragment_see_all
    ),
) {
    private val viewModel: SeeAllViewModel by viewModels()
    private lateinit var moviesAdapter: MoviesGridAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupHeader()
        setupList()
        setupSearch()
        observeMovies()
        observeLoadState()
    }

    private fun setupHeader() = with(binding) {
        (requireActivity() as AppCompatActivity).supportActionBar?.title =
            getString(viewModel.category.titleRes())
    }

    private fun setupList() {
        moviesAdapter = MoviesGridAdapter(::onMovieClicked)
        val footer = MoviesLoadStateAdapter { moviesAdapter.retry() }

        binding.recycler.layoutManager = GridLayoutManager(requireContext(), SPAN_COUNT).apply {
            spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
                // الـ footer ياخد الصف كله
                override fun getSpanSize(position: Int) =
                    if (position == moviesAdapter.itemCount) SPAN_COUNT else 1
            }
        }
        binding.recycler.adapter = moviesAdapter.withLoadStateFooter(footer)

        binding.btnRetry.setOnClickListener { moviesAdapter.retry() }
        binding.btnSearchEverywhere.setOnClickListener {
            // TODO: navigate to Search مع initialQuery = viewModel.query.value
        }
    }

    private fun setupSearch() {
        // نرجّع النص قبل ما نركّب الـ listener عشان ما يحصلش echo
        if (binding.etSearch.text.isNullOrEmpty()) {
            binding.etSearch.setText(viewModel.query.value)
        }
        binding.etSearch.doAfterTextChanged { viewModel.onQueryChanged(it?.toString().orEmpty()) }
    }

    private fun observeMovies() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.movies.collectLatest(moviesAdapter::submitData)
            }
        }
    }

    private fun observeLoadState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                moviesAdapter.loadStateFlow.collect { states ->
                    val isListEmpty = moviesAdapter.itemCount == 0
                    val refreshError = states.refresh as? LoadState.Error
                    val isLoading = states.refresh is LoadState.Loading ||
                            states.mediator?.refresh is LoadState.Loading
                    val isEmpty = isListEmpty && refreshError == null && !isLoading &&
                            states.append.endOfPaginationReached
                    val isSearching = viewModel.query.value.isNotBlank()

                    binding.progressBar.isVisible = isLoading && isListEmpty
                    binding.layoutError.isVisible = refreshError != null && isListEmpty
                    binding.layoutEmpty.isVisible = isEmpty
                    binding.recycler.isVisible = !isListEmpty

                    binding.tvEmpty.setText(
                        if (isSearching) R.string.see_all_no_match else R.string.see_all_empty
                    )
                    binding.btnSearchEverywhere.isVisible = isSearching

                    refreshError?.let {
                        binding.tvError.text = it.error.toDomainError().asMessage(requireContext())
                    }
                }
            }
        }
    }

    private fun onMovieClicked(movie: Movie) { /* TODO: Details */ }

    override fun onDestroyView() {
        binding.recycler.adapter = null
        super.onDestroyView()
    }
}