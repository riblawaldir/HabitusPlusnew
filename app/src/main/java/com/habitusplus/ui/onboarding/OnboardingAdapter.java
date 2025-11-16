package com.habitusplus.ui.onboarding;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.habitusplus.databinding.ItemOnboardingPageBinding;

import java.util.List;

public class OnboardingAdapter extends RecyclerView.Adapter<OnboardingAdapter.OnboardViewHolder> {

    private final List<OnboardItem> items;

    public OnboardingAdapter(List<OnboardItem> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public OnboardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemOnboardingPageBinding binding = ItemOnboardingPageBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new OnboardViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull OnboardViewHolder holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class OnboardViewHolder extends RecyclerView.ViewHolder {

        ItemOnboardingPageBinding binding;

        public OnboardViewHolder(ItemOnboardingPageBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(OnboardItem item) {
            binding.imgOnboard.setImageResource(item.image);
            binding.txtTitle.setText(item.title);
            binding.txtDescription.setText(item.description);
        }
    }
}
