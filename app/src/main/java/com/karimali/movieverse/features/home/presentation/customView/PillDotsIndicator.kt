package com.karimali.movieverse.features.home.presentation.customView

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.karimali.movieverse.R

class PillDotsIndicator @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    private val dot = 8.dp
    private val pillWidth = 20.dp
    private val gap = 6.dp

    private val activePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = ContextCompat.getColor(context, R.color.mv_indicator_active)
    }
    private val inactivePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = ContextCompat.getColor(context, R.color.mv_indicator_inactive)
    }

    private var count = 0
    private var selected = 0

    private var pager: ViewPager2? = null
    private var pendingPager: ViewPager2? = null

    private var observedAdapter: RecyclerView.Adapter<*>? = null

    private val Int.dp get() = this * resources.displayMetrics.density

    private val pageCallback = object : ViewPager2.OnPageChangeCallback() {
        override fun onPageSelected(position: Int) {
            selected = position
            invalidate()
        }
    }

    private val dataObserver = object : RecyclerView.AdapterDataObserver() {
        override fun onChanged() = refresh()
        override fun onItemRangeInserted(positionStart: Int, itemCount: Int) = refresh()
        override fun onItemRangeRemoved(positionStart: Int, itemCount: Int) = refresh()
    }

    /** لازم الـ adapter يكون متعيّن على الـ pager قبل ما تنادي الدالة دي. */
    fun attachTo(pager: ViewPager2) {
        detach()
        this.pager = pager
        pendingPager = pager
        pager.registerOnPageChangeCallback(pageCallback)
        observedAdapter = pager.adapter?.also { it.registerAdapterDataObserver(dataObserver) }
        refresh()
    }

    fun detach() {
        pager?.unregisterOnPageChangeCallback(pageCallback)
        observedAdapter?.unregisterAdapterDataObserver(dataObserver)
        pager = null
        observedAdapter = null
    }

    private fun refresh() {
        val newCount = pager?.adapter?.itemCount ?: 0
        selected = (pager?.currentItem ?: 0).coerceIn(0, maxOf(newCount - 1, 0))
        if (newCount != count) {
            count = newCount
            requestLayout()
        }
        invalidate()
    }

    override fun onMeasure(widthSpec: Int, heightSpec: Int) {
        val w = if (count == 0) 0f else pillWidth + (count - 1) * (dot + gap)
        setMeasuredDimension(w.toInt(), dot.toInt())
    }

    override fun onDraw(canvas: Canvas) {
        var x = 0f
        repeat(count) { i ->
            if (i == selected) {
                canvas.drawRoundRect(x, 0f, x + pillWidth, dot, dot / 2, dot / 2, activePaint)
                x += pillWidth + gap
            } else {
                canvas.drawCircle(x + dot / 2, dot / 2, dot / 2, inactivePaint)
                x += dot + gap
            }
        }
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        if (pager == null) pendingPager?.let { attachTo(it) }
    }

    override fun onDetachedFromWindow() {
        detach()
        super.onDetachedFromWindow()
    }
}