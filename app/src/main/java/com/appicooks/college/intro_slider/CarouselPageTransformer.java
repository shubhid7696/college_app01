package com.appicooks.college.intro_slider;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.ViewPager;

class CarouselPageTransformer implements ViewPager.PageTransformer {
    private int offSetX;
    private ViewPager viewPager;

    public CarouselPageTransformer(Context context) {
        this.offSetX = dp2px(context,180);
    }

    //=====Dp to pixel conversion=====
    private int dp2px(Context context, float dipVal) {
        float m = context.getResources().getDisplayMetrics().density;
        return (int) (dipVal * m + 0.5f);
    }

    @Override
    public void transformPage(@NonNull View page, float position) {
        if (viewPager == null){
            viewPager = (ViewPager) page.getParent();
        }

        int leftScr = page.getLeft() - viewPager.getScrollX();;
        int centerInScr = leftScr + page.getMeasuredWidth() / 2;
        int offSet_X = centerInScr - viewPager.getMeasuredWidth() / 2;
        float offSetRate = (float) offSet_X * 0.38f / viewPager.getMeasuredWidth();
        float scaleFactor = 1 - Math.abs(offSetRate);

        if (scaleFactor > 0) {
            page.setScaleX(scaleFactor);
            page.setScaleY(scaleFactor);
            page.setTranslationX(-offSetX * offSetRate);
            //ViewCompat.setElevation(view, 0.0f);
        }
        ViewCompat.setElevation(page, scaleFactor);
    }
}
