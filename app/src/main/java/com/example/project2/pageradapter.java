package com.example.project2;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

public class pageradapter extends FragmentStatePagerAdapter {
    int mNumOfTabs;

    @SuppressWarnings("deprecation")
    public pageradapter(FragmentManager fm, int NumOfTabs) {
        super(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
        this.mNumOfTabs = NumOfTabs;
    }

    @NonNull
    @Override
    public Fragment getItem(int position) {
        return tabfragment.newInstance("Konten Halaman " + (position + 1));
    }

    @Override
    public int getCount() {
        return mNumOfTabs;
    }
}