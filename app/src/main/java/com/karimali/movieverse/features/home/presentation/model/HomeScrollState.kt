package com.karimali.movieverse.features.home.presentation.model

data class SectionScroll(val position: Int = 0, val offset: Int = 0)

class HomeScrollState {
    var bannerPosition: Int = 0
    private val sections = mutableMapOf<String, SectionScroll>()

    fun getSection(id: String): SectionScroll = sections[id] ?: SectionScroll()
    fun saveSection(id: String, scroll: SectionScroll) { sections[id] = scroll }
}