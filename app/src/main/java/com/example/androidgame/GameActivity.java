package com.example.androidgame;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.androidgame.ui.login.LoginActivity;

public class GameActivity extends AppCompatActivity {

    private Button buttonStartBattle;
    private Button buttonInfo;
    private Button buttonBag;
    private Button buttonMap;
    private Button buttonSkills;
    private Button buttonGems;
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
        updateCharacterInfo();
    }

    private void initViews() {
        buttonStartBattle = findViewById(R.id.buttonStartBattle);
        buttonInfo = findViewById(R.id.buttonInfo);
        buttonBag = findViewById(R.id.buttonBag);
        buttonMap = findViewById(R.id.buttonMap);
        buttonSkills = findViewById(R.id.buttonSkills);
        buttonGems = findViewById(R.id.buttonGems);
    }

    private void setupListeners() {
        buttonStartBattle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleStartBattle();
            }
        });

        buttonInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleInfo();
            }
        });

        buttonBag.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleBag();
            }
        });

        buttonMap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleMap();
            }
        });

        buttonSkills.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleSkills();
            }
        });

        buttonGems.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleGems();
            }
        });
    }

    private void updateCharacterInfo() {
        if (character != null) {
            TextView textViewCharacterName = findViewById(R.id.textViewCharacterName);
            TextView textViewCharacterLevel = findViewById(R.id.textViewCharacterLevel);
            TextView textViewCharacterStats = findViewById(R.id.textViewCharacterStats);
            
            if (textViewCharacterName != null) {
                textViewCharacterName.setText("角色: " + character.getName());
            }
            
            if (textViewCharacterLevel != null) {
                textViewCharacterLevel.setText("等级: 140级");
            }
            
            if (textViewCharacterStats != null) {
                String stats = "生命: 3.74万\n攻击: 3916\n防御: 3614\n移速: 85\n暴击: 42.00%\n暴伤: 260.00%";
                textViewCharacterStats.setText(stats);
            }
        }
    }

    private void handleStartBattle() {
        // 开始战斗逻辑
        Toast.makeText(this, "开始战斗！", Toast.LENGTH_SHORT).show();
    }

    private void handleInfo() {
        // 信息功能逻辑
        Toast.makeText(this, "角色信息", Toast.LENGTH_SHORT).show();
    }

    private void handleBag() {
        // 背包功能逻辑
        Toast.makeText(this, "背包系统", Toast.LENGTH_SHORT).show();
    }

    private void handleMap() {
        // 跳转到游戏地图界面
        if (character != null) {
            Intent intent = new Intent(GameActivity.this, MapActivity.class);
            intent.putExtra("character", character);
            startActivity(intent);
        } else {
            Toast.makeText(this, "角色信息不存在", Toast.LENGTH_SHORT).show();
        }
    }

    private void handleSkills() {
        // 技能功能逻辑
        Toast.makeText(this, "技能系统", Toast.LENGTH_SHORT).show();
    }

    private void handleGems() {
        // 宝石功能逻辑
        Toast.makeText(this, "宝石系统", Toast.LENGTH_SHORT).show();
    }
}
