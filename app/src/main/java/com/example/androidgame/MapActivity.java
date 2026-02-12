package com.example.androidgame;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import java.util.List;
import java.util.Random;

public class MapActivity extends AppCompatActivity {

    private Character character;
    private Map gameMap;
    private PathFinder pathFinder;
    private TextView textViewCharacterInfo;
    private TextView textViewCoordinates;
    private Button buttonUp;
    private Button buttonDown;
    private Button buttonLeft;
    private Button buttonRight;
    private Button buttonBack;
    private View characterMarker;
    private RelativeLayout mapViewport;
    private RelativeLayout mapContainer;
    
    // 地图尺寸常量（dp）
    private static final float MAP_WIDTH = 187.5f;  // 30厘米
    private static final float MAP_HEIGHT = 125f;   // 20厘米
    
    // 草地图片资源ID数组
    private int[] grassResources = {
        R.drawable.cao1,
        R.drawable.cao2,
        R.drawable.cao3
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);

        // 接收从GameActivity传递过来的Character对象
        Intent intent = getIntent();
        if (intent != null) {
            character = (Character) intent.getSerializableExtra("character");
        }

        // 初始化地图
        gameMap = new Map();
        initializeObstacles();
        
        // 初始化路径查找器
        pathFinder = new PathFinder(gameMap);
        
        // 为角色设置地图
        if (character != null) {
            character.setMap(gameMap);
        }

        initViews();
        updateCharacterInfo();
        updateCharacterMarker();
        generateGrass();
        setupListeners();
    }
    
    private void initializeObstacles() {
        // 添加一些障碍物
        gameMap.addObstacle(20, 20, 10, 10);
        gameMap.addObstacle(70, 30, 15, 8);
        gameMap.addObstacle(30, 70, 8, 15);
        gameMap.addObstacle(60, 60, 12, 12);
    }

    private void initViews() {
        textViewCharacterInfo = findViewById(R.id.textViewCharacterInfo);
        textViewCoordinates = findViewById(R.id.textViewCoordinates);
        buttonUp = findViewById(R.id.buttonUp);
        buttonDown = findViewById(R.id.buttonDown);
        buttonLeft = findViewById(R.id.buttonLeft);
        buttonRight = findViewById(R.id.buttonRight);
        buttonBack = findViewById(R.id.buttonBack);
        characterMarker = findViewById(R.id.characterMarker);
        mapViewport = findViewById(R.id.mapViewport);
        mapContainer = findViewById(R.id.mapContainer);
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

    private void updateCharacterMarker() {
        if (character != null && characterMarker != null) {
            // 获取人物坐标
            int[] coords = character.getPosition();
            int x = coords[0];
            int y = coords[1];
            
            // 计算标记位置（将游戏坐标转换为地图上的位置）
            // 游戏世界是100x100的网格
            float mapX = (x / 100.0f) * MAP_WIDTH;
            float mapY = (y / 100.0f) * MAP_HEIGHT;
            
            // 确保标记不会超出地图范围
            if (mapX < 0) mapX = 0;
            if (mapX > MAP_WIDTH - 19) mapX = MAP_WIDTH - 19;
            if (mapY < 0) mapY = 0;
            if (mapY > MAP_HEIGHT - 19) mapY = MAP_HEIGHT - 19;
            
            // 更新标记位置
            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) characterMarker.getLayoutParams();
            params.leftMargin = (int) mapX;
            params.topMargin = (int) mapY;
            characterMarker.setLayoutParams(params);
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
        
        // 添加地图点击事件
        mapContainer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleMapClick(v);
            }
        });
        
        // 启动游戏循环
        startGameLoop();
    }
    
    private void startGameLoop() {
        final android.os.Handler handler = new android.os.Handler();
        Runnable gameLoop = new Runnable() {
            @Override
            public void run() {
                if (character != null && character.isMoving()) {
                    boolean stillMoving = character.updateMovement();
                    if (stillMoving || character.isMoving()) {
                        updateCharacterInfo();
                        updateCharacterMarker();
                    }
                }
                handler.postDelayed(this, 30); // 约33fps
            }
        };
        handler.post(gameLoop);
    }
    
    private void handleMapClick(View v) {
        if (character == null || pathFinder == null) return;
        
        // 使用示例目标位置（实际应用中需要处理真实的触摸事件）
        int gameX = 80;
        int gameY = 80;
        
        // 计算路径
        List<PathFinder.Node> path = pathFinder.findPath(character.getX(), character.getY(), gameX, gameY);
        if (path != null && !path.isEmpty()) {
            character.setPath(path);
            // 显示路径视觉反馈
            showPathVisualization(path);
        }
    }
    
    private void showPathVisualization(List<PathFinder.Node> path) {
        // 这里可以实现路径的视觉反馈，比如在地图上显示路径点
        // 简化版本：仅在日志中打印路径
        StringBuilder pathString = new StringBuilder("Path: ");
        for (PathFinder.Node node : path) {
            pathString.append("(").append(node.x).append(",").append(node.y).append(") ");
        }
        android.util.Log.d("MapActivity", pathString.toString());
    }

    private void handleMoveUp() {
        if (character != null) {
            boolean moved = character.moveUp();
            if (moved) {
                updateCharacterInfo();
                updateCharacterMarker();
            }
        }
    }

    private void handleMoveDown() {
        if (character != null) {
            boolean moved = character.moveDown();
            if (moved) {
                updateCharacterInfo();
                updateCharacterMarker();
            }
        }
    }

    private void handleMoveLeft() {
        if (character != null) {
            boolean moved = character.moveLeft();
            if (moved) {
                updateCharacterInfo();
                updateCharacterMarker();
            }
        }
    }

    private void handleMoveRight() {
        if (character != null) {
            boolean moved = character.moveRight();
            if (moved) {
                updateCharacterInfo();
                updateCharacterMarker();
            }
        }
    }

    private void handleBack() {
        // 返回游戏主界面
        Intent intent = new Intent(MapActivity.this, GameActivity.class);
        intent.putExtra("character", character);
        startActivity(intent);
        finish();
    }
    
    private void generateGrass() {
        if (mapContainer == null) return;
        
        Random random = new Random();
        int grassCount = 7; // 生成7个草地
        
        for (int i = 0; i < grassCount; i++) {
            // 创建ImageView
            ImageView grass = new ImageView(this);
            
            // 随机选择草地图片
            int grassIndex = random.nextInt(grassResources.length);
            grass.setImageResource(grassResources[grassIndex]);
            
            // 随机生成位置（在地图范围内）
            int x = random.nextInt((int) MAP_WIDTH - 50); // 50是图片估计宽度
            int y = random.nextInt((int) MAP_HEIGHT - 50); // 50是图片估计高度
            
            // 设置布局参数
            RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(
                    RelativeLayout.LayoutParams.WRAP_CONTENT,
                    RelativeLayout.LayoutParams.WRAP_CONTENT
            );
            params.leftMargin = x;
            params.topMargin = y;
            
            // 添加到地图容器
            grass.setLayoutParams(params);
            mapContainer.addView(grass);
        }
    }
}
