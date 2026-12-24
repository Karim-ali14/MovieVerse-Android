package com.karimali.movieverse.features.search.presentation.fragment

import android.os.Bundle
import android.view.View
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
import com.karimali.movieverse.databinding.FragmentSearchBinding
import com.karimali.movieverse.features.movies.domain.entities.Movie
import com.karimali.movieverse.features.movies.presentation.adapter.MoviesGridAdapter
import com.karimali.movieverse.features.search.presentation.viewmodel.SearchViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SearchFragment : BaseFragment<FragmentSearchBinding>(
    strategy = BindingStrategy.Bind(
        bind = FragmentSearchBinding::bind,
        layoutId = R.layout.fragment_search
    )
) {
    private val viewModel: SearchViewModel by viewModels()
    private lateinit var adapter: MoviesGridAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupList()
        setupSearchInput()
        observeMovies()
        observeLoadState()
    }

    private fun observeLoadState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED){
                adapter.loadStateFlow.collect { states ->
                    val hasQuery = viewModel.query.value.trim().isNotEmpty()
                    val isListEmpty = adapter.itemCount == 0
                    val refreshError = states.refresh as? LoadState.Error
                    val isLoading = states.refresh is LoadState.Loading

                    binding.progressBar.isVisible = hasQuery && isListEmpty && isLoading
                    binding.layoutError.isVisible = hasQuery && refreshError != null && isListEmpty
                    binding.layoutEmpty.isVisible = hasQuery && isListEmpty && !isLoading &&
                            refreshError == null && states.append.endOfPaginationReached
                    binding.recycler.isVisible = hasQuery && !isListEmpty

                    refreshError?.let {
                        binding.tvError.text = it.error.toDomainError().asMessage(requireContext())
                    }
                }
            }
        }
    }

    private fun observeMovies() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED){
                viewModel.movies.collectLatest(adapter::submitData)
            }
        }
    }

    private fun setupSearchInput() {
        if (binding.etSearch.text.isNullOrEmpty()) {
            binding.etSearch.setText(viewModel.query.value)
        }
        binding.etSearch.doAfterTextChanged { viewModel.setQuery(it?.toString() ?: "") }
    }

    private fun setupList() {
        adapter = MoviesGridAdapter(::onMovieClicked)
        val footer = MoviesLoadStateAdapter { adapter.retry() }

        binding.recycler.layoutManager = GridLayoutManager(requireContext(), SPAN_COUNT).apply {
            spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
                override fun getSpanSize(position: Int): Int {
                    return if (adapter.itemCount == position) SPAN_COUNT else 1
                }

            }
        }

        binding.recycler.adapter = adapter.withLoadStateFooter(footer)
        binding.btnRetry.setOnClickListener { adapter.retry() }
    }

    private fun onMovieClicked(movie: Movie) {

    }

    override fun onDestroyView() {
        binding.recycler.adapter = null
        super.onDestroyView()
    }
}