package com.mobikazi;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class FormActivity extends AppCompatActivity {

    public static final String EXTRA_NAME      = "extra_name";
    public static final String EXTRA_PHONE     = "extra_phone";
    public static final String EXTRA_ADDRESS   = "extra_address";
    public static final String EXTRA_EDUCATION = "extra_education";

    private TextInputEditText etName;
    private TextInputEditText etPhone;
    private TextInputEditText etAddress;
    private TextInputEditText etEducation;
    private MaterialButton    btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.form_title);
        }

        etName      = findViewById(R.id.etName);
        etPhone     = findViewById(R.id.etPhone);
        etAddress   = findViewById(R.id.etAddress);
        etEducation = findViewById(R.id.etEducation);
        btnSubmit   = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> submitForm());
    }

    private void submitForm() {
        String name      = getText(etName);
        String phone     = getText(etPhone);
        String address   = getText(etAddress);
        String education = getText(etEducation);

        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(phone)
                || TextUtils.isEmpty(address) || TextUtils.isEmpty(education)) {
            Toast.makeText(this, R.string.error_fill_all_fields, Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(FormActivity.this, SubmissionActivity.class);
        intent.putExtra(EXTRA_NAME,      name);
        intent.putExtra(EXTRA_PHONE,     phone);
        intent.putExtra(EXTRA_ADDRESS,   address);
        intent.putExtra(EXTRA_EDUCATION, education);
        startActivity(intent);
    }

    private String getText(TextInputEditText et) {
        return et.getText() != null ? et.getText().toString().trim() : "";
    }
}
