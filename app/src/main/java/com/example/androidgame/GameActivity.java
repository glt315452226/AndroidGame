package com.example.androidgame;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.example.androidgame.ui.login.LoginActivity;

public class GameActivity extends AppCompatActivity {

    private Button buttonPlay;
    private Button buttonSettings;
    private Button buttonLogout;
    private Character character;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        // 获取从CharacterSelectActivity传递过来的角色信息
        Intent intent = getIntent();
        if (intent != null) {
            character = (Character) intent.getSerializableExtra("character");
        }

        initViews();
        setupListeners();
    }

    private void initViews() {
        buttonPlay = findViewById(R.id.buttonPlay);
        buttonSettings = findViewById(R.id.buttonSettings);
        buttonLogout = findViewById(R.id.buttonLogout);
    }

    private void setupListeners() {
        buttonPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handlePlayGame();
            }
        });

        buttonSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleSettings();
            }
        });

        buttonLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleLogout();
            }
        });
    }

    private void handlePlayGame() {
        // 跳转到游戏地图界面
        if (character != null) {
            Intent intent = new Intent(GameActivity.this, MapActivity.class);
            intent.putExtra("character", character);
            startActivity(intent);
        } else {
            Toast.makeText(this, getString(R.string.error_character_not_found), Toast.LENGTH_SHORT).show();
        }
    }

    private void handleSettings() {
        // 设置功能逻辑
        Toast.makeText(this, getString(R.string.message_settings_in_progress), Toast.LENGTH_SHORT).show();
        // 这里可以添加设置页面的打开逻辑
    }

    private void handleLogout() {
        // 退出登录逻辑
        Intent intent = new Intent(GameActivity.this, LoginActivity.class);
        startActivity(intent);
        finish(); // 关闭当前游戏页面
    }
}
