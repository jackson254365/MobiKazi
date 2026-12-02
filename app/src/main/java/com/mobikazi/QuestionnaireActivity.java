package com.mobikazi;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class QuestionnaireActivity extends AppCompatActivity {

    private RadioGroup        rgGender;
    private TextInputEditText etAge;
    private CheckBox          cbEnglish;
    private CheckBox          cbKiswahili;
    private CheckBox          cbOther;
    private TextInputLayout   tilOtherLanguage;
    private TextInputEditText etOtherLanguage;
    private MaterialButton    btnSubmitQuestionnaire;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_questionnaire);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.questionnaire_title);
        }

        rgGender               = findViewById(R.id.rgGender);
        etAge                  = findViewById(R.id.etAge);
        cbEnglish              = findViewById(R.id.cbEnglish);
        cbKiswahili            = findViewById(R.id.cbKiswahili);
        cbOther                = findViewById(R.id.cbOther);
        tilOtherLanguage       = findViewById(R.id.tilOtherLanguage);
        etOtherLanguage        = findViewById(R.id.etOtherLanguage);
        btnSubmitQuestionnaire = findViewById(R.id.btnSubmitQuestionnaire);

        // Show/hide the "Other" text field based on checkbox state
        cbOther.setOnCheckedChangeListener((buttonView, isChecked) -> {
            tilOtherLanguage.setVisibility(isChecked ? View.VISIBLE : View.GONE);
            if (!isChecked && etOtherLanguage.getText() != null) {
                etOtherLanguage.setText("");
            }
        });

        btnSubmitQuestionnaire.setOnClickListener(v -> submitQuestionnaire());
    }

    private void submitQuestionnaire() {
        // --- Validate gender ---
        int selectedGenderId = rgGender.getCheckedRadioButtonId();
        if (selectedGenderId == -1) {
            Toast.makeText(this, R.string.error_select_gender, Toast.LENGTH_SHORT).show();
            return;
        }
        String gender = (selectedGenderId == R.id.rbMale) ? "Male" : "Female";

        // --- Validate age ---
        String ageStr = etAge.getText() != null ? etAge.getText().toString().trim() : "";
        if (TextUtils.isEmpty(ageStr)) {
            Toast.makeText(this, R.string.error_enter_age, Toast.LENGTH_SHORT).show();
            return;
        }

        // --- Validate languages ---
        boolean english   = cbEnglish.isChecked();
        boolean kiswahili = cbKiswahili.isChecked();
        boolean other     = cbOther.isChecked();

        if (!english && !kiswahili && !other) {
            Toast.makeText(this, R.string.error_select_language, Toast.LENGTH_SHORT).show();
            return;
        }

        String otherLanguage = "";
        if (other) {
            otherLanguage = etOtherLanguage.getText() != null
                    ? etOtherLanguage.getText().toString().trim() : "";
            if (TextUtils.isEmpty(otherLanguage)) {
                Toast.makeText(this, R.string.error_specify_other, Toast.LENGTH_SHORT).show();
                return;
            }
        }

        // --- Build summary ---
        StringBuilder languages = new StringBuilder();
        if (english)   languages.append("English");
        if (kiswahili) {
            if (languages.length() > 0) languages.append(", ");
            languages.append("Kiswahili");
        }
        if (other) {
            if (languages.length() > 0) languages.append(", ");
            languages.append(otherLanguage);
        }

        String summary = "Gender: " + gender + "\n"
                + "Age: " + ageStr + "\n"
                + "Languages: " + languages.toString();

        Toast.makeText(this, summary, Toast.LENGTH_LONG).show();
    }
}
