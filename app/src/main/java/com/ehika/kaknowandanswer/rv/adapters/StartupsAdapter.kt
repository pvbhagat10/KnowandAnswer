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

class StartupsAdapter(private var mContext: Context,
                      private var mStartups: List<Search_Model>,
                      private var isFragmnet: Boolean = false
) : RecyclerView.Adapter<StartupsAdapter.ViewHolder>() {

    private val currentUserId = FirebaseAuth.getInstance().currentUser!!.uid

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view =
            LayoutInflater.from(mContext).inflate(R.layout.rv_search_adapter, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val su = mStartups[position]

        Picasso.get().load(su.getImageUrl()).into(holder.ImageIv)
        holder.Img_su.text = su.getnameOfStartup()
/**
        holder.ImageIv?.setOnClickListener{
            val su_userid = Intent(mContext, StartupDetails::class.java)
            su_userid.flags = Intent.FLAG_ACTIVITY_NEW_TASK
            su_userid.putExtra("su_userid", su.getuserid())
            mContext.startActivity(su_userid)
        }*/

        checkSaveStatus(su.getuserid(), holder.save_button, holder.unsave_button)

        holder.save_button.setOnClickListener {
            currentUserId.let { it1 ->
                FirebaseDatabase.getInstance().reference.child("Saved").child(it1)
                    .child(su.getuserid()).setValue(true).addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            Toast.makeText(mContext, "Saved", Toast.LENGTH_LONG).show()
                        }
                    }
            }
        }
        holder.unsave_button.setOnClickListener {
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

        var ImageIv: ImageView? = itemView.findViewById(R.id.su_iv)
        var Img_su: TextView = itemView.findViewById(R.id.su_tv)
        var save_button: ImageView = itemView.findViewById(R.id.save_btn)
        var unsave_button: ImageView = itemView.findViewById(R.id.unsave_btn)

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