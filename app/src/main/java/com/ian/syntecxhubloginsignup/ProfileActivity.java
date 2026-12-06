package com.ian.syntecxhubloginsignup;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class ProfileActivity extends AppCompatActivity {

    TextView welcomeText, profileName, profileEmail;
    Button logoutButton;

    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        mAuth = FirebaseAuth.getInstance();

        welcomeText = findViewById(R.id.welcomeText);
        profileName = findViewById(R.id.profileName);
        profileEmail = findViewById(R.id.profileEmail);
        logoutButton = findViewById(R.id.logoutButton);

        FirebaseUser user = mAuth.getCurrentUser();

        if (user == null) {
            openLogin();
            return;
        }

        String name = user.getDisplayName();

        if (name == null || name.trim().isEmpty()) {
            name = "User";
        }

        welcomeText.setText("Welcome, " + name + "!");
        profileName.setText("Name: " + name);
        profileEmail.setText("Email: " + user.getEmail());

        logoutButton.setOnClickListener(v -> {
            mAuth.signOut();
            openLogin();
        });
    }

    private void openLogin() {
        Intent intent = new Intent(ProfileActivity.this,
                MainActivity.class);

        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK |
                Intent.FLAG_ACTIVITY_CLEAR_TASK);

        startActivity(intent);
        finish();
    }
}