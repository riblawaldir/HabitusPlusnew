package com.habitusplus.ui.onboarding;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;

import com.habitusplus.R;
import com.habitusplus.databinding.ActivityOnboardingBinding;
import com.habitusplus.ui.auth.LoginActivity;

import java.util.ArrayList;
import java.util.List;

public class OnboardingActivity extends AppCompatActivity {

    private ActivityOnboardingBinding binding;
    private OnboardingAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityOnboardingBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupOnboardingPages();
        setupButtons();
    }

    private void setupOnboardingPages() {
        List<OnboardItem> items = new ArrayList<>();
        items.add(new OnboardItem(R.mipmap.ic_launcher, "Track your habits", "Keep track of your daily routine."));
        items.add(new OnboardItem(R.mipmap.ic_launcher, "Improve yourself", "Follow goals and grow every day."));
        items.add(new OnboardItem(R.mipmap.ic_launcher, "Achieve success", "Build powerful habits for your life."));

        adapter = new OnboardingAdapter(items);
        binding.onboardingViewPager.setAdapter(adapter);
    }

    private void setupButtons() {
        binding.txtSkip.setOnClickListener(v -> goToLogin());

        binding.btnNext.setOnClickListener(v -> {
            int current = binding.onboardingViewPager.getCurrentItem();

            if (current < adapter.getItemCount() - 1) {
                binding.onboardingViewPager.setCurrentItem(current + 1);
            } else {
                goToLogin();
            }
        });
    }

    private void goToLogin() {
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }
}
