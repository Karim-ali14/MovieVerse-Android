package com.karimali.movieverse.features.home.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.karimali.movieverse.databinding.ItemHomeBannerBinding
import com.karimali.movieverse.databinding.MovieSectionLayoutBinding
import com.karimali.movieverse.features.movies.presentation.mapper.titleRes
import com.karimali.movieverse.features.home.presentation.model.HomeItem
import com.karimali.movieverse.features.home.presentation.model.HomeScrollState
import com.karimali.movieverse.features.home.presentation.model.SectionScroll
import com.karimali.movieverse.features.movies.domain.entities.Movie
import com.karimali.movieverse.features.movies.domain.entities.MovieCategory

class HomeAdapter(
    private val scrollState: HomeScrollState,
    private val onSeeAllClick: (MovieCategory) -> Unit,
    private val onMovieClick: (Movie) -> Unit
) : ListAdapter<HomeItem, RecyclerView.ViewHolder>(Diff) {

    private companion object {
        const val TYPE_BANNER = 0
        const val TYPE_SECTION = 1
    }

    private object Diff : DiffUtil.ItemCallback<HomeItem>() {
        override fun areItemsTheSame(old: HomeItem, new: HomeItem) = old.id == new.id
        override fun areContentsTheSame(old: HomeItem, new: HomeItem) = old == new
    }

    // pool مشترك بين كل الـ horizontal lists
    private val sectionPool = RecyclerView.RecycledViewPool()

    override fun getItemViewType(position: Int): Int = when (getItem(position)) {
        is HomeItem.Banner -> TYPE_BANNER
        is HomeItem.Section -> TYPE_SECTION
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            TYPE_BANNER -> BannerRowViewHolder(
                ItemHomeBannerBinding.inflate(inflater, parent, false)
            )
            else -> SectionViewHolder(
                MovieSectionLayoutBinding.inflate(inflater, parent, false)
            )
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = getItem(position)) {
            is HomeItem.Banner -> (holder as BannerRowViewHolder).bind(item)
            is HomeItem.Section -> (holder as SectionViewHolder).bind(item)
        }
    }

    override fun onViewRecycled(holder: RecyclerView.ViewHolder) {
        if (holder is SectionViewHolder) holder.saveScrollState()
        super.onViewRecycled(holder)
    }

    override fun onViewDetachedFromWindow(holder: RecyclerView.ViewHolder) {
        if (holder is SectionViewHolder) holder.saveScrollState()
        super.onViewDetachedFromWindow(holder)
    }

    // ---------- Banner ----------
    inner class BannerRowViewHolder(
        private val binding: ItemHomeBannerBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private val bannerAdapter = BannerAdapter(onMovieClick)

        init {
            binding.vpBanner.adapter = bannerAdapter
            binding.indicator.attachTo(binding.vpBanner)
            binding.vpBanner.registerOnPageChangeCallback(
                object : ViewPager2.OnPageChangeCallback() {
                    override fun onPageSelected(position: Int) {
                        scrollState.bannerPosition = position
                    }
                }
            )
        }

        fun bind(item: HomeItem.Banner) {
            bannerAdapter.submitList(item.movies) {
                binding.vpBanner.setCurrentItem(scrollState.bannerPosition, false)
            }
        }
    }

    // ---------- Section ----------
    inner class SectionViewHolder(
        private val binding: MovieSectionLayoutBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private val movieAdapter = MovieAdapter(onMovieClick)
        private var currentId: String? = null

        init {
            binding.recycler.apply {
                adapter = movieAdapter
                setHasFixedSize(true)
                setRecycledViewPool(sectionPool)
                (layoutManager as? LinearLayoutManager)?.initialPrefetchItemCount = 4
            }
        }

        fun bind(item: HomeItem.Section) {
            currentId = item.id
            binding.tvSectionTitle.setText(item.category.titleRes())
            binding.seeAll.setOnClickListener { onSeeAllClick(item.category) }
            movieAdapter.submitList(item.movies) {
                val saved = scrollState.getSection(item.id)
                (binding.recycler.layoutManager as? LinearLayoutManager)
                    ?.scrollToPositionWithOffset(saved.position, saved.offset)
            }
        }

        fun saveScrollState() {
            val id = currentId ?: return
            val lm = binding.recycler.layoutManager as? LinearLayoutManager ?: return
            val first = lm.findFirstVisibleItemPosition()
            if (first == RecyclerView.NO_POSITION) return
            val offset = lm.findViewByPosition(first)?.left ?: 0
            scrollState.saveSection(id, SectionScroll(first, offset))
        }
    }
}