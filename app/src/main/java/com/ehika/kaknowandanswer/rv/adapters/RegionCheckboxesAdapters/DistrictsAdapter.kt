package com.ehika.kaknowandanswer.rv.adapters.RegionCheckboxesAdapters

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Typeface
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import androidx.recyclerview.widget.RecyclerView
import com.ehika.kaknowandanswer.R
import com.ehika.kaknowandanswer.rv.model.regionCheckBoxesModel.Districts.*
import com.ehika.kaknowandanswer.rv.model.regionCheckBoxesModel.DistrictsModel

class DistrictsAdapter(
    private val context: Context,
    var regionList: List<DistrictsModel>,
) : RecyclerView.Adapter<DistrictsAdapter.RegionCheckboxViewHolder>() {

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
        val region = regionList[position]

        holder.checkBox.setOnCheckedChangeListener(null)
        holder.checkBox.isChecked = region.isChecked

        val params: ViewGroup.MarginLayoutParams =
            holder.checkBox.layoutParams as ViewGroup.MarginLayoutParams

        when (region.regionType) {
            State -> {
                holder.checkBox.text = region.State
                holder.checkBox.textSize = 20f
                holder.checkBox.typeface = Typeface.SERIF
                params.setMargins(0, 0, 0, 0)
                holder.checkBox.layoutParams = params
            }
            District -> {
                holder.checkBox.text = region.District
                holder.checkBox.typeface = Typeface.SERIF
                params.setMargins(0, 0, 0, 0)
                holder.checkBox.layoutParams = params
            }
        }

        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
            if (region.isChecked != isChecked) {
                region.isChecked = isChecked

                when (region.regionType) {
                    State -> {
                        val indexList = mutableListOf<Int>()
                        regionList.filter { it.regionType != State }.forEach {
                            it.isChecked = isChecked
                            indexList.add(regionList.indexOf(it))
                        }
                        indexList.forEach {
                            notifyItemChanged(it)
                        }
                    }
                    District -> {
                        isDistrictAllRegionsSameStatus()
                    }
                }
            }
        }

        if (region.regionType == District) {
            if (holder.checkBox.isChecked)
                selectedDistrictsCheckboxes.add(holder.checkBox.text.toString())
            if (!holder.checkBox.isChecked) {
                selectedDistrictsCheckboxes.remove(holder.checkBox.text.toString())
            }
        }
    }

    private fun isDistrictAllRegionsSameStatus(category: String? = null) {

        val row: DistrictsModel
        var isChecked = true
        var position = 0

        if (category != null) {
            val categoryRow =
                regionList.find { it.regionType == District && it.State == category }
            categoryRow?.let {
                val subList =
                    regionList.filter { it.State == it.State && it.regionType == District }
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
                regionList.filter { it.regionType != State && it.isChecked }.size == regionList.size - 1
            position = 0
        }
        updateHeader(row, isChecked, position)
    }


    private fun updateHeader(region: DistrictsModel, isChecked: Boolean, position: Int) {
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
    fun setStateList(regions: List<DistrictsModel>) {
        regionList = regions
        notifyDataSetChanged()
    }

    companion object {
        var selectedDistrictsCheckboxes: ArrayList<String> = ArrayList()
    }

}