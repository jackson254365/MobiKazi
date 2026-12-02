package com.mobikazi;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class SubmissionActivity extends AppCompatActivity {

    private TextView       tvName;
    private TextView       tvPhone;
    private TextView       tvAddress;
    private TextView       tvEducation;
    private MaterialButton btnQuestionnaire;

    // Passed-through user data for the questionnaire screen (not needed there, but kept for future use)
    private String name;
    private String phone;
    private String address;
    private String education;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_submission);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.submission_title);
        }

        tvName           = findViewById(R.id.tvName);
        tvPhone          = findViewById(R.id.tvPhone);
        tvAddress        = findViewById(R.id.tvAddress);
        tvEducation      = findViewById(R.id.tvEducation);
        btnQuestionnaire = findViewById(R.id.btnQuestionnaire);

        // Retrieve data from FormActivity
        Intent intent = getIntent();
        name      = intent.getStringExtra(FormActivity.EXTRA_NAME);
        phone     = intent.getStringExtra(FormActivity.EXTRA_PHONE);
        address   = intent.getStringExtra(FormActivity.EXTRA_ADDRESS);
        education = intent.getStringExtra(FormActivity.EXTRA_EDUCATION);

        tvName.setText(name);
        tvPhone.setText(phone);
        tvAddress.setText(address);
        tvEducation.setText(education);

        btnQuestionnaire.setOnClickListener(v -> {
            Intent q = new Intent(SubmissionActivity.this, QuestionnaireActivity.class);
            startActivity(q);
        });
    }
}
