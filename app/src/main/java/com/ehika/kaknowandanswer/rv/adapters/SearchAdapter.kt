package com.ehika.kaknowandanswer.rv.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.ehika.kaknowandanswer.R
import com.ehika.kaknowandanswer.rv.model.Search_Model
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.squareup.picasso.Picasso

class SearchAdapter(
    private var mContext: Context,
    private var mStartups: List<Search_Model>,
    private var isFragment: Boolean = false
) : RecyclerView.Adapter<SearchAdapter.ViewHolder>() {

    private val currentUserId = FirebaseAuth.getInstance().currentUser!!.uid

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view =
            LayoutInflater.from(mContext).inflate(R.layout.rv_search_adapter, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val su = mStartups[position]
        Picasso.get().load(su.getImageUrl()).into(holder.imageIv)
        holder.imgSU.text = su.getnameOfStartup()


        /**holder.imageIv?.setOnClickListener {
            val suUserid = Intent(mContext, StartupDetails::class.java)
            suUserid.flags = Intent.FLAG_ACTIVITY_NEW_TASK
            suUserid.putExtra("su_userid", su.getuserid())
            mContext.startActivity(suUserid)
        }*/

        checkSaveStatus(su.getuserid(), holder.saveButton, holder.unSaveButton)

        holder.saveButton.setOnClickListener {
            currentUserId.let { it1 ->
                FirebaseDatabase.getInstance().reference.child("Saved").child(it1)
                    .child(su.getuserid()).setValue(true).addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            Toast.makeText(mContext, "Saved", Toast.LENGTH_LONG).show()
                        }
                    }
            }
        }
        holder.unSaveButton.setOnClickListener {
            currentUserId.let { it1 ->
                FirebaseDatabase.getInstance().reference.child("Saved").child(it1)
                    .child(su.getuserid()).removeValue().addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            Toast.makeText(mContext, "Unsaved", Toast.LENGTH_LONG).show()
                        }
                    }
            }
        }

    }

    override fun getItemCount(): Int {
        return mStartups.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        var imageIv: ImageView? = itemView.findViewById(R.id.su_iv)
        var imgSU: TextView = itemView.findViewById(R.id.su_tv)
        var saveButton: ImageView = itemView.findViewById(R.id.save_btn)
        var unSaveButton: ImageView = itemView.findViewById(R.id.unsave_btn)

    }

    private fun checkSaveStatus(Userid: String, SaveButton: ImageView, UnSaveButton: ImageView) {
        val SaveRef = currentUserId.let { it1 ->
            FirebaseDatabase.getInstance().reference.child("Saved").child(it1)
        }

        SaveRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.child(Userid).exists()) {
                    SaveButton.visibility = View.GONE
                    UnSaveButton.visibility = View.VISIBLE
                } else {
                    SaveButton.visibility = View.VISIBLE
                    UnSaveButton.visibility = View.GONE
                }
            }

            override fun onCancelled(error: DatabaseError) {
            }

        })
    }

}