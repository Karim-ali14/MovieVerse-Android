package com.karimali.movieverse.core.presentation.paging

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.paging.LoadState
import androidx.paging.LoadStateAdapter
import androidx.recyclerview.widget.RecyclerView
import com.karimali.movieverse.databinding.ItemLoadStateBinding

class MoviesLoadStateAdapter(
    private val onRetry: () -> Unit
) : LoadStateAdapter<MoviesLoadStateAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, loadState: LoadState) = ViewHolder(
        ItemLoadStateBinding.inflate(LayoutInflater.from(parent.context), parent, false),
        onRetry
    )

    override fun onBindViewHolder(holder: ViewHolder, loadState: LoadState) =
        holder.bind(loadState)

    class ViewHolder(
        private val binding: ItemLoadStateBinding,
        onRetry: () -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        init { binding.btnRetry.setOnClickListener { onRetry() } }

        fun bind(state: LoadState) = with(binding) {
            progress.isVisible = state is LoadState.Loading
            btnRetry.isVisible = state is LoadState.Error
        }
    }
}