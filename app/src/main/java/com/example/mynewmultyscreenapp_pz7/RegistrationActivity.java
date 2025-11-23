package com.example.mynewmultyscreenapp_pz7;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class RegistrationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);
    }

    public void onCheckboxClicked(View view) {
        CheckBox checkBox = (CheckBox) view;
        TextView selectionTextView = findViewById(R.id.selectionTextView);

        if (checkBox.isChecked()) {
            selectionTextView.setText(getString(R.string.selection_on));
            checkBox.setText(getString(R.string.checkbox_text_on));
        } else {
            selectionTextView.setText(getString(R.string.selection_off));
            checkBox.setText(getString(R.string.checkbox_text_off));
        }
    }

    public void onRegisterButtonClick(View view) {
        Intent intent = new Intent(this, HomeActivity.class);
        startActivity(intent);
    }
}