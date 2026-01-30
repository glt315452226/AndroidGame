package com.example.androidgame.ui.login;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.androidgame.CharacterSelectActivity;
import com.example.androidgame.R;

public class LoginActivity extends AppCompatActivity {

    private EditText editTextUsername;
    private EditText editTextPassword;
    private Button buttonLogin;
    private Button buttonRegister;
    private TextView textViewError;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initViews();
        setupListeners();
    }

    private void initViews() {
        editTextUsername = findViewById(R.id.editTextUsername);
        editTextPassword = findViewById(R.id.editTextPassword);
        buttonLogin = findViewById(R.id.buttonLogin);
        buttonRegister = findViewById(R.id.buttonRegister);
        textViewError = findViewById(R.id.textViewError);
    }

    private void setupListeners() {
        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleLogin();
            }
        });

        buttonRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleRegister();
            }
        });
    }

    private void handleLogin() {
        String username = editTextUsername.getText().toString().trim();
        String password = editTextPassword.getText().toString().trim();

        if (validateInputs(username, password)) {
            if (authenticateUser(username, password)) {
                navigateToCharacterSelectActivity();
            } else {
                showError(getString(R.string.error_invalid_credentials));
            }
        }
    }

    private boolean validateInputs(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            showError(getString(R.string.error_empty_fields));
            return false;
        }
        hideError();
        return true;
    }

    private boolean authenticateUser(String username, String password) {
        // 简单的本地验证，实际应用中应该连接服务器验证
        // 这里使用硬编码的用户名密码进行演示
        return username.equals("admin") && password.equals("123456");
    }

    private void handleRegister() {
        // 注册功能实现
        // 这里只是简单的提示，实际应用中应该实现完整的注册逻辑
        Toast.makeText(this, getString(R.string.message_register_in_progress), Toast.LENGTH_SHORT).show();
    }

    private void navigateToCharacterSelectActivity() {
        Intent intent = new Intent(LoginActivity.this, CharacterSelectActivity.class);
        startActivity(intent);
        finish(); // 关闭当前登录页面
    }

    private void showError(String message) {
        textViewError.setText(message);
        textViewError.setVisibility(View.VISIBLE);
    }

    private void hideError() {
        textViewError.setVisibility(View.GONE);
    }
}
