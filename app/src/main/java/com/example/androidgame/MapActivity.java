package com.example.androidgame;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MapActivity extends AppCompatActivity {

    private Character character;
    private TextView textViewCharacterInfo;
    private TextView textViewCoordinates;
    private Button buttonUp;
    private Button buttonDown;
    private Button buttonLeft;
    private Button buttonRight;
    private Button buttonBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);

        // 接收从GameActivity传递过来的Character对象
        Intent intent = getIntent();
        if (intent != null) {
            character = (Character) intent.getSerializableExtra("character");
        }

        initViews();
        updateCharacterInfo();
        setupListeners();
    }

    private void initViews() {
        textViewCharacterInfo = findViewById(R.id.textViewCharacterInfo);
        textViewCoordinates = findViewById(R.id.textViewCoordinates);
        buttonUp = findViewById(R.id.buttonUp);
        buttonDown = findViewById(R.id.buttonDown);
        buttonLeft = findViewById(R.id.buttonLeft);
        buttonRight = findViewById(R.id.buttonRight);
        buttonBack = findViewById(R.id.buttonBack);
    }

    private void updateCharacterInfo() {
        if (character != null) {
            String info = "角色：" + character.getName() + "（" + character.getGender() + "）\n" +
                    "生命值：" + character.getHealth() + "\n" +
                    "魔法值：" + character.getMana();
            textViewCharacterInfo.setText(info);
            
            String coordinates = "当前坐标：" + character.getCoordinates();
            textViewCoordinates.setText(coordinates);
        }
    }

    private void setupListeners() {
        buttonUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleMoveUp();
            }
        });

        buttonDown.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleMoveDown();
            }
        });

        buttonLeft.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleMoveLeft();
            }
        });

        buttonRight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleMoveRight();
            }
        });

        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleBack();
            }
        });
    }

    private void handleMoveUp() {
        if (character != null) {
            character.moveUp();
            updateCharacterInfo();
        }
    }

    private void handleMoveDown() {
        if (character != null) {
            character.moveDown();
            updateCharacterInfo();
        }
    }

    private void handleMoveLeft() {
        if (character != null) {
            character.moveLeft();
            updateCharacterInfo();
        }
    }

    private void handleMoveRight() {
        if (character != null) {
            character.moveRight();
            updateCharacterInfo();
        }
    }

    private void handleBack() {
        // 返回游戏主界面
        Intent intent = new Intent(MapActivity.this, GameActivity.class);
        intent.putExtra("character", character);
        startActivity(intent);
        finish();
    }
}
