package com.karimali.movieverse.features.home.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.karimali.movieverse.core.common.extensions.loadingImageUrl
import com.karimali.movieverse.databinding.BannerItemLayoutBinding
import com.karimali.movieverse.features.movies.domain.entities.Movie

class BannerAdapter(
    private val onMovieClick: (Movie) -> Unit
) : ListAdapter<Movie, BannerAdapter.BannerViewHolder>(Diff) {

    private object Diff : DiffUtil.ItemCallback<Movie>() {
        override fun areItemsTheSame(old: Movie, new: Movie) = old.id == new.id
        override fun areContentsTheSame(old: Movie, new: Movie) = old == new
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BannerViewHolder {
        val binding = BannerItemLayoutBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return BannerViewHolder(binding, onMovieClick)
    }

    override fun onBindViewHolder(holder: BannerViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class BannerViewHolder(
        private val binding: BannerItemLayoutBinding,
        private val onMovieClick: (Movie) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(movie: Movie) = with(binding) {
            mvImg.loadingImageUrl(url = movie.posterUrl)
            txtMovieName.text = movie.title
            txtMovieDescription.text = movie.toBannerSubtitle()
            root.setOnClickListener { onMovieClick(movie) }
        }

        private fun Movie.toBannerSubtitle(): String =
            listOfNotNull(releaseDate?.take(4), "★ ${"%.1f".format(rating)}").joinToString(" • ")
    }
}