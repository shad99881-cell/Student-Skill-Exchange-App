package com.example.skillswap;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/**
 * Adapter for displaying skills in RecyclerView with rating support
 */
public class SkillAdapter extends RecyclerView.Adapter<SkillAdapter.SkillViewHolder> {

    private Context context;
    private List<Skill> skillList;
    private Helper dbHelper;

    public SkillAdapter(Context context, List<Skill> skillList) {
        this.context = context;
        this.skillList = skillList != null ? skillList : new ArrayList<>();
        this.dbHelper = new Helper(context);
    }

    @NonNull
    @Override
    public SkillViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_skill, parent, false);
        return new SkillViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SkillViewHolder holder, int position) {
        Skill skill = skillList.get(position);

        holder.tvSkillName.setText(skill.getSkillName());
        holder.tvOwner.setText("by " + skill.getOwnerName());
        holder.tvCategoryLevel.setText(skill.getCategory() + " • " + skill.getLevel());
        holder.tvDescription.setText(skill.getDescription());

        holder.ratingBar.setRating(skill.getRating());

        // Update rating when user changes it
        holder.ratingBar.setOnRatingBarChangeListener((ratingBar, rating, fromUser) -> {
            if (fromUser) {
                skill.setRating(rating);
                if (skill.getId() != null && !skill.getId().equals("0")) {
                    dbHelper.updateSkillRating(skill.getId(), rating);
                }
            }
        });

        // Open exchange request when clicking on skill card
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ExchangeRequestActivity.class);
            intent.putExtra("skillName", skill.getSkillName());
            intent.putExtra("ownerName", skill.getOwnerName());
            intent.putExtra("ownerEmail", skill.getOwnerEmail());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return skillList.size();
    }

    public void updateList(List<Skill> newList) {
        this.skillList = newList != null ? newList : new ArrayList<>();
        notifyDataSetChanged();
    }

    static class SkillViewHolder extends RecyclerView.ViewHolder {
        TextView tvSkillName, tvOwner, tvCategoryLevel, tvDescription;
        RatingBar ratingBar;

        public SkillViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSkillName = itemView.findViewById(R.id.tvSkillName);
            tvOwner = itemView.findViewById(R.id.tvOwner);
            tvCategoryLevel = itemView.findViewById(R.id.tvCategoryLevel);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            ratingBar = itemView.findViewById(R.id.ratingBar);
        }
    }
}