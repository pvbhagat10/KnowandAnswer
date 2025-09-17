package com.ehika.kaknowandanswer.rv.adapters

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Typeface
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import androidx.recyclerview.widget.RecyclerView
import com.ehika.kaknowandanswer.R
import com.ehika.kaknowandanswer.rv.model.ProductTypesModel
import com.ehika.kaknowandanswer.rv.model.Types

class ProductTypesAdapter(
    private val context: Context,
    var productTypesList: List<ProductTypesModel>,
) : RecyclerView.Adapter<ProductTypesAdapter.ProductTypesViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductTypesViewHolder {
        return ProductTypesViewHolder(
            LayoutInflater.from(context).inflate(R.layout.checkbox, parent, false)
        )
    }

    override fun getItemCount(): Int {
        return productTypesList.size
    }

    override fun onBindViewHolder(holder: ProductTypesViewHolder, position: Int) {

        val productType = productTypesList[position]

        holder.checkBox.setOnCheckedChangeListener(null)
        holder.checkBox.isChecked = productType.isChecked

        when (productType.productType) {
            Types.Type -> {
                holder.checkBox.text = productType.typeName
                holder.checkBox.typeface = Typeface.SERIF
            }
        }

        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
            if (holder.checkBox.isChecked) {
                selectedProductTypes.add(holder.checkBox.text.toString())
                noOfTypes += 1
            }
            if (!holder.checkBox.isChecked) {
                selectedProductTypes.remove(holder.checkBox.text.toString())
                noOfTypes -= 1
            }
        }
    }

    class ProductTypesViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val checkBox: CheckBox = itemView.findViewById(R.id.Checkbox)
    }

    @SuppressLint("NotifyDataSetChanged")
    fun setProductTypeList(products: List<ProductTypesModel>) {
        productTypesList = products
        notifyDataSetChanged()
    }


    companion object {
        var selectedProductTypes: ArrayList<String> = ArrayList()
        var noOfTypes: Int = 0
    }
}