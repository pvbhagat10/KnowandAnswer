package com.ehika.kaknowandanswer.rv.adapters

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.ehika.kaknowandanswer.R
import com.ehika.kaknowandanswer.rv.model.QuizRefModel
import com.squareup.picasso.Picasso

data class QuizData(val quizUID: String)

class QuizRefAdapter(
    private var mContext: Context,
    private var mQuizRefModel: List<QuizRefModel>,
    private var isFragment: Boolean = false
) : RecyclerView.Adapter<QuizRefAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view =
            LayoutInflater.from(mContext).inflate(R.layout.rv_quiz_reference_adapter, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val quizRef = mQuizRefModel[position]

        holder.quizRefLayout.visibility = View.GONE
        Picasso.get().load(quizRef.getTitleImageUrl()).placeholder(R.drawable.ic_baseline_image_200)
            .into(holder.imageView)

           /** val fragment = QuizDetailsFragment()
            val quizUID = Bundle()
            quizUID.putString("quizUID", quizRef.getQuizUID())
            fragment.arguments = quizUID
            (mContext as MainActivity).supportFragmentManager.beginTransaction()
                .replace(R.id.fl_wrapper, fragment, "QuizDetailsFragment")
                .disallowAddToBackStack().commit()

        holder.title.text = quizRef.getQuizTitle()
        holder.companyName.text = quizRef.getCompanyName()*/
    }

    override fun getItemCount(): Int {
        return mQuizRefModel.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var imageView: ImageView = itemView.findViewById(R.id.quizRefImage)
        var title: TextView = itemView.findViewById(R.id.quizTitle)
        var companyName: TextView = itemView.findViewById(R.id.companyName)
        var saveBtn: ImageView = itemView.findViewById(R.id.save)
        var unSaveBtn: ImageView = itemView.findViewById(R.id.unSave)
        var quizRefLayout: LinearLayout = itemView.findViewById(R.id.quizRefLayout)
    }
}