package com.example.gradingsystem.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.example.gradingsystem.R;
import com.example.gradingsystem.fragments.DashboardFragment;
import com.example.gradingsystem.fragments.GradesFragment;
import com.example.gradingsystem.fragments.StudentsFragment;
import com.example.gradingsystem.fragments.SubjectsFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private final Fragment[] fragments = {
        new DashboardFragment(),
        new StudentsFragment(),
        new SubjectsFragment(),
        new GradesFragment()
    };
    private final int[] navIds = {
        R.id.nav_dashboard, R.id.nav_students, R.id.nav_subjects, R.id.nav_grades
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView nav = findViewById(R.id.bottom_nav);
        loadFragment(0);

        nav.setOnItemSelectedListener(item -> {
            for (int i = 0; i < navIds.length; i++) {
                if (item.getItemId() == navIds[i]) { loadFragment(i); return true; }
            }
            return false;
        });
    }

    private void loadFragment(int idx) {
        getSupportFragmentManager().beginTransaction()
            .setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out)
            .replace(R.id.container, fragments[idx])
            .commit();
    }
}
