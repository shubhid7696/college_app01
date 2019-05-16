package com.appicooks.college.main_home_screens.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.appicooks.college.R
import es.dmoral.toasty.Toasty
import kotlinx.android.synthetic.main.layout_home_post.view.*

class HomePostsAdapter(val items: ArrayList<String>, val context: Context?) : RecyclerView.Adapter<HomePostsAdapter.MyViewHolder>(), View.OnClickListener {
    override fun onClick(v: View?) {
        //  TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
        when(v?.id){
            R.id.time -> showToast()
            R.id.like ->
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        //  TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
        return MyViewHolder(LayoutInflater.from(context).inflate(R.layout.layout_home_post, parent, false))
    }

    override fun getItemCount(): Int {
        return items.size
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        //  TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
        holder.itemView.time.setText(items.get(position))
        holder.itemView.time.setOnClickListener(this)
        holder.itemView.imageView2.setImageResource(R.drawable.slide_1)
    }

    class MyViewHolder(view : View) : RecyclerView.ViewHolder(view) {
    }
}