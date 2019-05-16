package com.appicooks.college.main_home_screens


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

import com.appicooks.college.R
import com.appicooks.college.main_home_screens.adapters.HomePostsAdapter
import kotlinx.android.synthetic.main.fragment_home.*
import kotlinx.android.synthetic.main.fragment_home.view.*
import java.util.ArrayList

class HomeFragment : Fragment() {

    private val list = ArrayList<String>()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        val v = inflater.inflate(R.layout.fragment_home, container, false)

        fillData()

        v.home_post_rv.apply {
            layoutManager = LinearLayoutManager(activity)
            adapter = HomePostsAdapter(list,context)
        }
//        v.home_post_rv.layoutManager = LinearLayoutManager(activity)
//        v.home_post_rv.adapter = HomePostsAdapter(list, context)

        return v
    }


    private fun fillData() {
        list.add("zero")
        list.add("one")
        list.add("two")
        list.add("three")
        list.add("four")
        list.add("five")
        list.add("six")
        list.add("seven")
        list.add("eight")
        list.add("nine")
        list.add("ten")
        list.add("eleven")
        list.add("tweleve")
        list.add("thirteen")
        list.add("fourteen")
        list.add("fifteen")
        list.add("sixteen")
        list.add("seventeen")
    }


}
