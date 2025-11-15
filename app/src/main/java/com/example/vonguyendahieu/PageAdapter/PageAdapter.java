package com.example.vonguyendahieu.PageAdapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.vonguyendahieu.Page1Fragment;
import com.example.vonguyendahieu.Page2Fragment;
import com.example.vonguyendahieu.Page3Fragment;

public class PageAdapter extends FragmentStateAdapter {
    public static final int NUM_PAGES = 3;

    public PageAdapter(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new Page1Fragment();
            case 1:
                return new Page2Fragment();
            case 2:
                return new Page3Fragment();
            default:
                return new Page1Fragment();
        }
    }

    @Override
    public int getItemCount() {
        return NUM_PAGES;
    }
}
