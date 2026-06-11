package com.example.skillswap;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/**
 * Home Fragment - Main dashboard with quick actions
 */
public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        TextView tvGreeting = view.findViewById(R.id.tvGreeting);
        Button btnViewSkills = view.findViewById(R.id.btnViewSkills);
        Button btnSearchSkills = view.findViewById(R.id.btnSearchSkills);
        Button btnAddSkill = view.findViewById(R.id.btnAddSkill);
        Button btnMyRequests = view.findViewById(R.id.btnMyRequests);

        tvGreeting.setText(UserSession.getInstance().getFullName());

        btnViewSkills.setOnClickListener(v -> startActivity(new Intent(getActivity(), ViewSkillsActivity.class)));
        btnSearchSkills.setOnClickListener(v -> startActivity(new Intent(getActivity(), SearchSkillsActivity.class)));
        btnAddSkill.setOnClickListener(v -> startActivity(new Intent(getActivity(), AddSkillActivity.class)));
        btnMyRequests.setOnClickListener(v -> startActivity(new Intent(getActivity(), MyRequestsActivity.class)));

        return view;
    }
}