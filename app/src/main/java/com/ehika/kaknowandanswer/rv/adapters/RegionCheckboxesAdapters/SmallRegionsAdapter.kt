package com.ehika.ehi.rv.adapters.RegionCheckboxesAdapters

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Typeface
import android.util.DisplayMetrics
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import androidx.recyclerview.widget.RecyclerView
import com.ehika.ehi.rv.model.RegionCheckBoxesModel.Regions
import com.ehika.ehi.rv.model.RegionCheckBoxesModel.SmallRegionModel
import com.ehika.kaknowandanswer.R


class SmallRegionsAdapter(
    private val context: Context,
    var regionList: List<SmallRegionModel>,
) : RecyclerView.Adapter<SmallRegionsAdapter.RegionCheckboxViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RegionCheckboxViewHolder {
        return RegionCheckboxViewHolder(
            LayoutInflater.from(context).inflate(
                R.layout.checkbox,
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: RegionCheckboxViewHolder, position: Int) {
       /** val region = regionList[position]

        holder.checkBox.setOnCheckedChangeListener(null)
        holder.checkBox.isChecked = region.isChecked

        val params: ViewGroup.MarginLayoutParams =
            holder.checkBox.layoutParams as ViewGroup.MarginLayoutParams

        when (region.regionType) {
            Regions.District -> {
                holder.checkBox.text = region.District
                holder.checkBox.textSize = 20f
                holder.checkBox.typeface = Typeface.SERIF
                params.setMargins(0, 0, 0, 0)
                holder.checkBox.layoutParams = params
            }
            Regions.Region -> {
                holder.checkBox.text = region.RegionName
                holder.checkBox.typeface = Typeface.SERIF
                params.setMargins(0, 0, 0, 0)
                holder.checkBox.layoutParams = params
            }
            else -> {}
        }

        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
            if (region.isChecked != isChecked) {
                region.isChecked = isChecked

                when (region.regionType) {
                    Regions.District -> {
                        val indexList = mutableListOf<Int>()
                        regionList.filter { it.regionType != District }.forEach {
                            it.isChecked = isChecked
                            indexList.add(regionList.indexOf(it))
                        }
                        indexList.forEach {
                            notifyItemChanged(it)
                        }
                    }
                    Regions.Region -> {
                        isRegionsAllRegionsSameStatus()
                    }
                }
            }
        }

        if (region.regionType == Regions.Region) {
            if (holder.checkBox.isChecked)
                selectedRegionsCheckboxes.add(holder.checkBox.text.toString())
            if (!holder.checkBox.isChecked) {
                selectedRegionsCheckboxes.remove(holder.checkBox.text.toString())
            }
        }*/
    }

    private fun isRegionsAllRegionsSameStatus(category: String? = null) {
/**
        val row: SmallRegionModel
        var isChecked = true
        var position = 0

        if (category != null) {
            val categoryRow =
                regionList.find { it.regionType == Region && it.District == category }
            categoryRow?.let {
                val subList =
                    regionList.filter { it.District == it.District && it.regionType == Region }
                isChecked = subList.filter { it.isChecked }.size == subList.size
                position = regionList.indexOf(categoryRow)
            }
            if (categoryRow == null)
                return
            else
                row = categoryRow
        } else {
            row = regionList[0]
            isChecked =
                regionList.filter { it.regionType != District && it.isChecked }.size == regionList.size - 1
            position = 0
        }
        updateHeader(row, isChecked, position)*/
    }


    private fun updateHeader(region: SmallRegionModel, isChecked: Boolean, position: Int) {
        if (region.isChecked != isChecked) {
            region.isChecked = isChecked
            notifyItemChanged(position)
        }
    }

    override fun getItemCount(): Int {
        return regionList.size
    }

    class RegionCheckboxViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val checkBox: CheckBox = itemView.findViewById(R.id.Checkbox)
    }

    @SuppressLint("NotifyDataSetChanged")
    fun setDistrictsList(regions: List<SmallRegionModel>) {
        regionList = regions
        notifyDataSetChanged()
    }

    private fun convertDpToPixel(dp: Float, context: Context): Float {
        return dp * (context.resources
            .displayMetrics.densityDpi.toFloat() / DisplayMetrics.DENSITY_DEFAULT)
    }

    companion object {
        var selectedRegionsCheckboxes: ArrayList<String> = ArrayList()
    }

}