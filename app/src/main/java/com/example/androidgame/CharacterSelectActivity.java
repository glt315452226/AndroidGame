package com.example.androidgame;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;

public class CharacterSelectActivity extends AppCompatActivity {

    private EditText editTextCharacterName;
    private RadioButton radioButtonMale;
    private RadioButton radioButtonFemale;
    private Button buttonConfirm;
    private TextView textViewError;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_character_select);

        initViews();
        setupListeners();
    }

    private void initViews() {
        editTextCharacterName = findViewById(R.id.editTextCharacterName);
        radioButtonMale = findViewById(R.id.radioButtonMale);
        radioButtonFemale = findViewById(R.id.radioButtonFemale);
        buttonConfirm = findViewById(R.id.buttonConfirm);
        textViewError = findViewById(R.id.textViewError);
    }

    private void setupListeners() {
        buttonConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleCharacterSelection();
            }
        });

        // 设置单选按钮组，确保只能选择一个性别
        radioButtonMale.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                radioButtonFemale.setChecked(false);
            }
        });

        radioButtonFemale.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                radioButtonMale.setChecked(false);
            }
        });
    }

    private void handleCharacterSelection() {
        String characterName = editTextCharacterName.getText().toString().trim();
        String gender = getSelectedGender();

        if (validateInputs(characterName, gender)) {
            navigateToGameActivity(characterName, gender);
        }
    }

    private String getSelectedGender() {
        if (radioButtonMale.isChecked()) {
            return "男性";
        } else if (radioButtonFemale.isChecked()) {
            return "女性";
        }
        return "";
    }

    private boolean validateInputs(String characterName, String gender) {
        if (characterName.isEmpty()) {
            showError(getString(R.string.error_empty_character_name));
            return false;
        }

        if (gender.isEmpty()) {
            showError(getString(R.string.error_empty_gender));
            return false;
        }

        hideError();
        return true;
    }

    private void navigateToGameActivity(String characterName, String gender) {
        // 创建Character对象，初始化属性系统
        Character character = new Character(characterName, gender);
        
        Intent intent = new Intent(CharacterSelectActivity.this, GameActivity.class);
        intent.putExtra("character", character);
        startActivity(intent);
        finish(); // 关闭当前人物选择页面
    }

    private void showError(String message) {
        textViewError.setText(message);
        textViewError.setVisibility(View.VISIBLE);
    }

    private void hideError() {
        textViewError.setVisibility(View.GONE);
    }
}
