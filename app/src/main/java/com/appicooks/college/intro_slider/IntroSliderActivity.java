package com.appicooks.college.intro_slider;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import me.relex.circleindicator.CircleIndicator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.appicooks.college.MainActivity;
import com.appicooks.college.R;
import com.appicooks.college.intro_slider.adapter.ViewPagerAdapter;
import com.appicooks.college.utils.SharedPrefs;
import com.google.android.material.chip.Chip;

import java.util.PrimitiveIterator;

public class IntroSliderActivity extends AppCompatActivity {

    private ViewPager mViewPager;
    private CircleIndicator indicator;
    private Chip skip,next;
    private Boolean firstTimeUser = true;
    private SharedPrefs mSharedPrefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intro_slider);

        initiateViews();

    }

    private void initiateViews() {
        mViewPager = findViewById(R.id.intro_view_pager);
        mViewPager.setAdapter(new ViewPagerAdapter());
        mViewPager.setPageMargin(30);
        mViewPager.setPageTransformer(false,new CarouselPageTransformer(this));

        indicator = findViewById(R.id.indicator);
        indicator.setViewPager(mViewPager);
// optional
        //adapter.registerDataSetObserver(indicator.getDataSetObserver());

        //----------GETTING INSTANCE OF SHARED PREFRENCE.----------
        mSharedPrefs = SharedPrefs.getInstance(this);

        skip = findViewById(R.id.skip_chip);
        next = findViewById(R.id.next_chip);

        skip.setOnClickListener(MyClickListener);
        next.setOnClickListener(MyClickListener);
    }

    View.OnClickListener MyClickListener = new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            switch (v.getId()){

                case R.id.skip_chip:
                    startMainActivity();
                    break;

                case R.id.next_chip:
                    //TODO: change current item size check condition with array list of slide_5 or titles.
                    //to be displayed in slider screen.
                    int currentItem = mViewPager.getCurrentItem();
                    if (currentItem<=3){
                        currentItem++;
                        mViewPager.setCurrentItem(currentItem,true);
                    }
                    else
                        startMainActivity();
                    break;
            }
        }
    };

    private void startMainActivity() {
        Intent intent = new Intent(this, MainActivity.class);
        //------------------animation with fade_in and Fade_out effect.------------------
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        startActivity(intent);

        mSharedPrefs.setFirstTimeUser(true);
        finish();
    }
}
