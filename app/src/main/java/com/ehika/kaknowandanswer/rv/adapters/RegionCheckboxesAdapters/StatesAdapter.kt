package com.ehika.ehi.rv.adapters.RegionCheckboxesAdapters

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Typeface
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import androidx.recyclerview.widget.RecyclerView
import com.ehika.kaknowandanswer.R
import com.ehika.kaknowandanswer.rv.model.regionCheckBoxesModel.States
import com.ehika.kaknowandanswer.rv.model.regionCheckBoxesModel.StatesModel

class StatesAdapter(
    private val context: Context,
    var regionList: List<StatesModel>,
) : RecyclerView.Adapter<StatesAdapter.RegionCheckboxViewHolder>() {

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
            States.Country -> {
                holder.checkBox.text = region.Country
                holder.checkBox.textSize = 20f
                holder.checkBox.typeface = Typeface.SERIF
                params.setMargins(0, 0, 0, 0)
                holder.checkBox.layoutParams = params
            }
            States.CountryState -> {
                holder.checkBox.text = region.State
                holder.checkBox.typeface = Typeface.SERIF
                params.setMargins(0, 0, 0, 0)
                holder.checkBox.layoutParams = params
            }
        }

        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
            if (region.isChecked != isChecked) {
                region.isChecked = isChecked

                when (region.regionType) {
                    States.Country -> {
                        val indexList = mutableListOf<Int>()
                        regionList.filter { it.regionType != States.Country }.forEach {
                            it.isChecked = isChecked
                            indexList.add(regionList.indexOf(it))
                        }
                        indexList.forEach {
                            notifyItemChanged(it)
                        }
                    }
                    States.CountryState -> {
                        isStatesSameStatus()
                    }
                }
            }
        }

        if (region.regionType == States.CountryState) {
            if (holder.checkBox.isChecked)
                selectedStatesCheckboxes.add(holder.checkBox.text.toString())
            if (!holder.checkBox.isChecked) {
                selectedStatesCheckboxes.remove(holder.checkBox.text.toString())
            }
        }
    }

    private fun isStatesSameStatus(category: String? = null) {

        val row: StatesModel
        var isChecked = true
        var position = 0

        if (category != null) {
            val categoryRow =
                regionList.find { it.regionType == States.CountryState && it.Country == category }
            categoryRow?.let {
                val subList =
                    regionList.filter { it.Country == it.Country && it.regionType == States.CountryState }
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
                regionList.filter { it.regionType != States.Country && it.isChecked }.size == regionList.size - 1
            position = 0
        }
        updateHeader(row, isChecked, position)
    }


    private fun updateHeader(region: StatesModel, isChecked: Boolean, position: Int) {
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
    fun setCountryList(regions: List<StatesModel>) {
        regionList = regions
        notifyDataSetChanged()
    }

    companion object {
        var selectedStatesCheckboxes: ArrayList<String> = ArrayList()
    }

}