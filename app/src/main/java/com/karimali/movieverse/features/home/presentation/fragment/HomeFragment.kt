package com.karimali.movieverse.features.home.presentation.fragment

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.karimali.movieverse.R
import com.karimali.movieverse.core.presentation.UiState
import com.karimali.movieverse.core.presentation.base.BaseFragment
import com.karimali.movieverse.core.presentation.base.BindingStrategy
import com.karimali.movieverse.core.ui.asMessage
import com.karimali.movieverse.databinding.FragmentHomeBinding
import com.karimali.movieverse.features.home.presentation.adapter.HomeAdapter
import com.karimali.movieverse.features.home.presentation.model.HomeItem
import com.karimali.movieverse.features.home.presentation.viewmodel.HomeViewModel
import com.karimali.movieverse.features.movies.domain.entities.Movie
import com.karimali.movieverse.features.movies.domain.entities.MovieCategory
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>(
    strategy = BindingStrategy.Bind(
        bind = FragmentHomeBinding::bind,
        layoutId = R.layout.fragment_home
    ),
) {
    private val viewModel: HomeViewModel by viewModels()

    private lateinit var homeAdapter: HomeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        homeAdapter = HomeAdapter(
            scrollState = viewModel.scrollState,
            onSeeAllClick = ::onSeeAllClicked,
            onMovieClick = ::onMovieClicked
        )
        binding.recycler.adapter = homeAdapter
        setupClicks()
        observeState()
    }

    private fun setupClicks() = with(binding) {
        btnRetry.setOnClickListener { viewModel.refresh() }
        etSearch.setOnClickListener { /* TODO: navigate to Search */ }
    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect(::render)
            }
        }
    }

    private fun render(state: UiState<List<HomeItem>>) = with(binding) {
        progressBar.isVisible = state is UiState.Loading
        layoutError.isVisible = state is UiState.Error
        recycler.isVisible = state is UiState.Success

        when (state) {
            is UiState.Success -> homeAdapter.submitList(state.data)
            is UiState.Error -> tvError.text = state.error.asMessage(requireContext())
            else -> Unit
        }
    }

    private fun onSeeAllClicked(category: MovieCategory) {
        findNavController().navigate(
            HomeFragmentDirections.actionHomeFragmentToSeeAllFragment(
                category
            )
        )
    }

    private fun onMovieClicked(movie: Movie) { /* TODO */
    }

    override fun onDestroyView() {
        binding.recycler.adapter = null  // بيعمل detach للـ holders فتتحفظ الـ scroll states
        super.onDestroyView()
    }
}