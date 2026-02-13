package com.example.androidgame;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Map implements Serializable {
    private static final int MAP_WIDTH = 100;
    private static final int MAP_HEIGHT = 100;
    
    // 使用稀疏矩阵存储障碍物位置
    private boolean[][] obstacleGrid;
    private List<Obstacle> obstacles;
    
    public Map() {
        obstacleGrid = new boolean[MAP_HEIGHT][MAP_WIDTH];
        obstacles = new ArrayList<>();
    }
    
    // 添加障碍物
    public void addObstacle(int x, int y, int width, int height) {
        Obstacle obstacle = new Obstacle(x, y, width, height);
        obstacles.add(obstacle);
        
        // 更新障碍物网格
        for (int i = y; i < y + height && i < MAP_HEIGHT; i++) {
            for (int j = x; j < x + width && j < MAP_WIDTH; j++) {
                obstacleGrid[i][j] = true;
            }
        }
    }
    
    // 检查位置是否可通行
    public boolean isPassable(int x, int y) {
        if (x < 0 || x >= MAP_WIDTH || y < 0 || y >= MAP_HEIGHT) {
            return false;
        }
        return !obstacleGrid[y][x];
    }
    
    // 检查移动是否合法
    public boolean canMove(int fromX, int fromY, int toX, int toY) {
        // 检查目标位置是否在边界内
        if (toX < 0 || toX >= MAP_WIDTH || toY < 0 || toY >= MAP_HEIGHT) {
            return false;
        }
        
        // 检查目标位置是否可通行
        if (obstacleGrid[toY][toX]) {
            return false;
        }
        
        return true;
    }
    
    // 获取地图宽度
    public int getWidth() {
        return MAP_WIDTH;
    }
    
    // 获取地图高度
    public int getHeight() {
        return MAP_HEIGHT;
    }
    
    // 获取障碍物列表
    public List<Obstacle> getObstacles() {
        return obstacles;
    }
    
    // 障碍物类
    public static class Obstacle implements Serializable {
        private int x;
        private int y;
        private int width;
        private int height;
        
        public Obstacle(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }
        
        public int getX() {
            return x;
        }
        
        public int getY() {
            return y;
        }
        
        public int getWidth() {
            return width;
        }
        
        public int getHeight() {
            return height;
        }
    }
}
