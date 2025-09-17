package com.ehika.kaknowandanswer.rv.adapters

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.ehika.kaknowandanswer.R
import com.ehika.kaknowandanswer.rv.model.PostsModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.squareup.picasso.Picasso

class PostsAdapter(
    private var mContext: Context,
    private var mPosts: List<PostsModel>,
    private var isFragment: Boolean = false
) : RecyclerView.Adapter<PostsAdapter.ViewHolder>() {

    private val currentUserId = FirebaseAuth.getInstance().currentUser!!.uid

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view =
            LayoutInflater.from(mContext).inflate(R.layout.rv_posts_layout, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val post = mPosts[position]

        Picasso.get().load(post.getImageURL()).placeholder(R.drawable.ic_baseline_image_200)
            .into(holder.imageUrl)

        holder.title.text = post.getTitle()
        holder.description.text = post.getShortDescription()
        holder.date.text = post.getDateAndTime()

        val priceValue: String = post.getTotalPrice().toString() + " \u20B9"
        holder.price.text = priceValue

        val statusAvailable = post.getStatus()

        val uid = post.getUID()
/**
        holder.view.setOnClickListener {
            val postUID = Intent(mContext, QuizActivity::class.java)
            postUID.flags = Intent.FLAG_ACTIVITY_NEW_TASK
            postUID.putExtra("postUID", uid)
            mContext.startActivity(postUID)
        }*/

        if (statusAvailable == "Inactive") {
            holder.status.text = mContext.resources.getString(R.string.activate)
            holder.status.setTextColor(Color.parseColor("#288C44"))

            holder.activate.setOnClickListener {
                updateStatus("Active", uid)
            }
        } else {
            holder.status.text = mContext.resources.getString(R.string.deactivate)
            holder.status.setTextColor(Color.parseColor("#E00001"))

            holder.activate.setOnClickListener {
                updateStatus("Inactive", uid)
            }
        }

        holder.delete.setOnClickListener {
            deleteQuiz(uid, statusAvailable)
        }
    }

    private fun deleteQuiz(uid: String, statusAvailable: String) {
        val quizDeleteRef: DatabaseReference =
            FirebaseDatabase.getInstance().reference.child(currentUserId).child("Quiz").child(uid)

        if ( statusAvailable == "Inactive")
        quizDeleteRef.removeValue()
        else {
            val activeQuizRef: DatabaseReference =
                FirebaseDatabase.getInstance().reference.child("Active Quiz").child(uid)

            activeQuizRef.removeValue().addOnCompleteListener { task ->
                if (task.isSuccessful){
                    quizDeleteRef.removeValue()
                }
            }

        }
    }

    private fun updateStatus(status: String, uid: String) {
        val quizRef: DatabaseReference =
            FirebaseDatabase.getInstance().reference.child(currentUserId).child("Quiz").child(uid)

        val quizRefMap = HashMap<String, Any>()
        quizRefMap["status"] = status

        val activeQuizRef: DatabaseReference =
            FirebaseDatabase.getInstance().reference.child("Active Quiz").child(uid)

        if (status == "Active") {
            activeQuizRef.setValue(true).addOnCompleteListener {
                quizRef.updateChildren(quizRefMap).addOnCompleteListener { task ->
                    if (task.isSuccessful)
                        Toast.makeText(
                            mContext,
                            mContext.resources.getString(R.string.postActivated),
                            Toast.LENGTH_LONG
                        ).show()
                    else
                        Toast.makeText(
                            mContext,
                            mContext.resources.getString(R.string.postStatusNotChanged),
                            Toast.LENGTH_LONG
                        ).show()

                }
            }
        } else {
            activeQuizRef.removeValue().addOnCompleteListener {
                quizRef.updateChildren(quizRefMap).addOnCompleteListener { task ->
                    if (task.isSuccessful)
                        Toast.makeText(
                            mContext,
                            mContext.resources.getString(R.string.postDeactivated),
                            Toast.LENGTH_LONG
                        ).show()
                    else
                        Toast.makeText(
                            mContext,
                            mContext.resources.getString(R.string.postStatusNotChanged),
                            Toast.LENGTH_LONG
                        ).show()
                }
            }

        }
    }

    override fun getItemCount(): Int {
        return mPosts.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var imageUrl: ImageView? = itemView.findViewById(R.id.postsImage)
        var status: TextView = itemView.findViewById(R.id.changeStatus)
        var activate: CardView = itemView.findViewById(R.id.activateBtn)
        val title: TextView = itemView.findViewById(R.id.title)
        val price: TextView = itemView.findViewById(R.id.price)
        val description: TextView = itemView.findViewById(R.id.description)
        val date: TextView = itemView.findViewById(R.id.date)
        val delete: CardView = itemView.findViewById(R.id.deleteBtn)
        val view: CardView = itemView.findViewById(R.id.viewBtn)

    }
}