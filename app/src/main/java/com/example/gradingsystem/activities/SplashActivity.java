package com.example.gradingsystem.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.AlphaAnimation;
import android.view.animation.TranslateAnimation;
import android.view.animation.AnimationSet;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.gradingsystem.R;
import com.example.gradingsystem.database.DatabaseHelper;

public class SplashActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        DatabaseHelper.getInstance(this);

        TextView tvTitle = findViewById(R.id.tv_title);
        TextView tvSub   = findViewById(R.id.tv_subtitle);
        TextView tvTag   = findViewById(R.id.tv_tagline);
        TextView dot1    = findViewById(R.id.dot1);
        TextView dot2    = findViewById(R.id.dot2);
        TextView dot3    = findViewById(R.id.dot3);

        anim(tvTitle, 0, 60);
        anim(tvSub, 150, 40);
        anim(tvTag, 350, 0);
        pulse(dot1, 700);
        pulse(dot2, 900);
        pulse(dot3, 1100);

        new Handler().postDelayed(() -> startActivity(new Intent(this, MainActivity.class)), 2500);
    }

    private void anim(android.view.View v, long delay, float fromY) {
        AnimationSet set = new AnimationSet(true);
        TranslateAnimation slide = new TranslateAnimation(0, 0, fromY, 0);
        slide.setDuration(600); slide.setStartOffset(delay);
        AlphaAnimation fade = new AlphaAnimation(0f, 1f);
        fade.setDuration(600); fade.setStartOffset(delay);
        set.addAnimation(slide); set.addAnimation(fade);
        set.setFillAfter(true);
        v.startAnimation(set);
    }

    private void pulse(android.view.View v, long delay) {
        AlphaAnimation a = new AlphaAnimation(0.2f, 1f);
        a.setDuration(400); a.setStartOffset(delay);
        a.setRepeatCount(android.view.animation.Animation.INFINITE);
        a.setRepeatMode(android.view.animation.Animation.REVERSE);
        v.startAnimation(a);
    }
}
