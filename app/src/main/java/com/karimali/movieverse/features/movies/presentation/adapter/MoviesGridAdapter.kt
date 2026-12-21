package com.karimali.movieverse.features.movies.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.karimali.movieverse.core.common.extensions.loadingImageUrl
import com.karimali.movieverse.databinding.ItemMovieGridBinding
import com.karimali.movieverse.features.movies.domain.entities.Movie

class MoviesGridAdapter(
    private val onMovieClick: (Movie) -> Unit
) : PagingDataAdapter<Movie, MoviesGridAdapter.ViewHolder>(Diff) {

    private object Diff : DiffUtil.ItemCallback<Movie>() {
        override fun areItemsTheSame(old: Movie, new: Movie) = old.id == new.id
        override fun areContentsTheSame(old: Movie, new: Movie) = old == new
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = ViewHolder(
        ItemMovieGridBinding.inflate(LayoutInflater.from(parent.context), parent, false),
        onMovieClick
    )

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        getItem(position)?.let(holder::bind)
    }

    class ViewHolder(
        private val binding: ItemMovieGridBinding,
        private val onMovieClick: (Movie) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(movie: Movie) = with(binding) {
            imgPoster.loadingImageUrl(url = movie.posterUrl)
            txtTitle.text = movie.title
            txtRating.text = "★ ${"%.1f".format(movie.rating)}"
            root.setOnClickListener { onMovieClick(movie) }
        }
    }
}