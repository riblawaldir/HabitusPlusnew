package com.habitusplus.ui.main;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.habitusplus.databinding.ActivityGoalsBinding;

public class GoalsActivity extends AppCompatActivity {

    private ActivityGoalsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityGoalsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
    }
}
