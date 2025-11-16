package com.habitusplus.ui.main;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.habitusplus.databinding.ActivityHabitsBinding;

public class HabitsActivity extends AppCompatActivity {

    private ActivityHabitsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHabitsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
    }
}
