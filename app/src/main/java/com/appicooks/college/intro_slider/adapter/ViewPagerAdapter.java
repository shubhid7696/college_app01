package com.appicooks.college.intro_slider.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.appicooks.college.R;
import com.appicooks.college.intro_slider.IntroSliderActivity;

import java.util.ArrayList;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;

public class ViewPagerAdapter extends PagerAdapter {

    int images[] = {R.drawable.slide_1,R.drawable.slide_3,R.drawable.slide_5,R.drawable.slide_1,R.drawable.slide_3};
    @NonNull
    @Override
    public Object instantiateItem(@NonNull ViewGroup parent, int position) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_on_boarding,parent,false);

        ImageView img = view.findViewById(R.id.onBoarding_imageView);
        TextView title_text = view.findViewById(R.id.onBoarding_title);

        //TODO : update it when you put actual data.
        img.setImageResource(images[position]);
        //title_text.setText();

        parent.addView(view);

        return view;
    }

    @Override
    public int getCount() {
        //TODO : update it when you put actual data.

        return 5;
    }

    @Override
    public boolean isViewFromObject(@NonNull View view, @NonNull Object object) {
        return view==object;
    }

    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        container.removeView((View) object);
    }
}
