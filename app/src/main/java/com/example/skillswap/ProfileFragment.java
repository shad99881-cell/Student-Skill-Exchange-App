package com.example.skillswap;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/**
 * Profile Fragment with debugging for Edit Profile
 */
public class ProfileFragment extends Fragment {

    private TextView tvFullName, tvEmail, tvUniversityId;
    private Button btnEditProfile, btnLogout;
    private RecyclerView rvMySkills;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            View view = inflater.inflate(R.layout.fragment_profile, container, false);

            // Initialize Views
            tvFullName = view.findViewById(R.id.tvFullName);
            tvEmail = view.findViewById(R.id.tvEmail);
            tvUniversityId = view.findViewById(R.id.tvUniversityId);
            btnEditProfile = view.findViewById(R.id.btnEditProfile);
            btnLogout = view.findViewById(R.id.btnLogout);
            rvMySkills = view.findViewById(R.id.rvMySkills);

            loadUserData();

            // Edit Profile Button with debugging
            if (btnEditProfile != null) {
                btnEditProfile.setOnClickListener(v -> {
                    Toast.makeText(requireContext(), "✅ Edit Profile Button Clicked", Toast.LENGTH_SHORT).show();
                    try {
                        Intent intent = new Intent(requireContext(), EditProfileActivity.class);
                        startActivity(intent);
                    } catch (Exception e) {
                        Toast.makeText(requireContext(), "❌ Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                        e.printStackTrace();
                    }
                });
            } else {
                Toast.makeText(requireContext(), "❌ btnEditProfile not found!", Toast.LENGTH_LONG).show();
            }

            // Logout Button
            if (btnLogout != null) {
                btnLogout.setOnClickListener(v -> logoutUser());
            }

            return view;

        } catch (Exception e) {
            Toast.makeText(requireContext(), "ProfileFragment Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            e.printStackTrace();
            return null;
        }
    }

    private void loadUserData() {
        UserSession session = UserSession.getInstance();

        if (tvFullName != null) tvFullName.setText(session.getFullName() != null ? session.getFullName() : "No Name");
        if (tvEmail != null) tvEmail.setText(session.getEmail() != null ? session.getEmail() : "No Email");
        if (tvUniversityId != null) tvUniversityId.setText(session.getUniversityId() != null ? session.getUniversityId() : "No ID");

        // Load My Skills
        if (rvMySkills != null) {
            Helper dbHelper = new Helper(requireContext());
            List<Skill> mySkills = dbHelper.getMySkills(session.getEmail());

            // Fixed constructor - now passing Context + List
            SkillAdapter adapter = new SkillAdapter(requireContext(), mySkills);
            rvMySkills.setLayoutManager(new LinearLayoutManager(requireContext()));
            rvMySkills.setAdapter(adapter);
        }
    }

    private void logoutUser() {
        UserSession.getInstance().logout();
        requireActivity().finishAffinity();
        startActivity(new Intent(requireContext(), LoginActivity.class));
    }
}