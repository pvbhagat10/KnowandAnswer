package com.ehika.kaknowandanswer.rv.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.ehika.kaknowandanswer.R
import com.ehika.kaknowandanswer.rv.model.SU_Type_Model
import com.squareup.picasso.Picasso

class SUTypesAdapter(
    private var mContext: Context,
    private var mTypes: List<SU_Type_Model>,
    private var isFragmnet: Boolean = false
) : RecyclerView.Adapter<SUTypesAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view =
            LayoutInflater.from(mContext).inflate(R.layout.rv_home_fragment_adapter, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val su_type = mTypes[position]

        Picasso.get().load(su_type.imageUrl).into(holder.ImageIv)
        holder.su_type.text = su_type.type
        /**holder.ImageIv?.setOnClickListener{
            val su_type_ada = Intent(mContext, show_startups::class.java)
            su_type_ada.flags = Intent.FLAG_ACTIVITY_NEW_TASK
            su_type_ada.putExtra("su_type", su_type.type)
            mContext.startActivity(su_type_ada)
        }*/
    }

    override fun getItemCount(): Int {
        return mTypes.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        var ImageIv: ImageView? = itemView.findViewById(R.id.su_type_iv)
        var su_type: TextView = itemView.findViewById(R.id.su_type_tv)

    }
}