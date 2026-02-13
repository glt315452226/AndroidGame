package com.example.androidgame;

import java.io.Serializable;
import java.util.List;

public class Character implements Serializable {
    private String name;
    private String gender;
    private int health;
    private int mana;
    private int strength;
    private int defense;
    private int agility;
    private int intelligence;
    private int spirit;
    private int x;
    private int y;
    private Map map;
    private List<PathFinder.Node> path;
    private int pathIndex;
    private long lastMoveTime;
    private int moveSpeed; // 移动速度，毫秒每步

    // 构造方法，初始化默认属性值
    public Character(String name, String gender) {
        this.name = name;
        this.gender = gender;
        // 初始化标准化属性值
        this.health = 100;
        this.mana = 100;
        this.strength = 1;
        this.defense = 1;
        this.agility = 1;
        this.intelligence = 1;
        this.spirit = 1;
        // 初始化坐标，默认在地图中心
        this.x = 50;
        this.y = 50;
        this.map = null;
        this.path = null;
        this.pathIndex = 0;
        this.lastMoveTime = 0;
        this.moveSpeed = 200; // 默认移动速度：200毫秒每步
    }
    
    public void setMap(Map map) {
        this.map = map;
    }
    
    public Map getMap() {
        return map;
    }

    // Getter方法
    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public int getHealth() {
        return health;
    }

    public int getMana() {
        return mana;
    }

    public int getStrength() {
        return strength;
    }

    public int getDefense() {
        return defense;
    }

    public int getAgility() {
        return agility;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public int getSpirit() {
        return spirit;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    // Setter方法，支持属性修改
    public void setName(String name) {
        this.name = name;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public void setAgility(int agility) {
        this.agility = agility;
    }

    public void setIntelligence(int intelligence) {
        this.intelligence = intelligence;
    }

    public void setSpirit(int spirit) {
        this.spirit = spirit;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    // 增加属性值的方法
    public void increaseHealth(int value) {
        this.health += value;
    }

    public void increaseMana(int value) {
        this.mana += value;
    }

    public void increaseStrength(int value) {
        this.strength += value;
    }

    public void increaseDefense(int value) {
        this.defense += value;
    }

    public void increaseAgility(int value) {
        this.agility += value;
    }

    public void increaseIntelligence(int value) {
        this.intelligence += value;
    }

    public void increaseSpirit(int value) {
        this.spirit += value;
    }

    // 减少属性值的方法
    public void decreaseHealth(int value) {
        this.health -= value;
        if (this.health < 0) {
            this.health = 0;
        }
    }

    public void decreaseMana(int value) {
        this.mana -= value;
        if (this.mana < 0) {
            this.mana = 0;
        }
    }

    // 移动方法
    public boolean moveUp() {
        int newY = y - 1;
        if (map == null) {
            if (newY >= 0) {
                y = newY;
                onMoveSuccess();
                return true;
            }
        } else {
            if (map.canMove(x, y, x, newY)) {
                y = newY;
                onMoveSuccess();
                return true;
            } else {
                onMoveFailed();
            }
        }
        return false;
    }

    public boolean moveDown() {
        int newY = y + 1;
        if (map == null) {
            if (newY < 100) {
                y = newY;
                onMoveSuccess();
                return true;
            }
        } else {
            if (map.canMove(x, y, x, newY)) {
                y = newY;
                onMoveSuccess();
                return true;
            } else {
                onMoveFailed();
            }
        }
        return false;
    }

    public boolean moveLeft() {
        int newX = x - 1;
        if (map == null) {
            if (newX >= 0) {
                x = newX;
                onMoveSuccess();
                return true;
            }
        } else {
            if (map.canMove(x, y, newX, y)) {
                x = newX;
                onMoveSuccess();
                return true;
            } else {
                onMoveFailed();
            }
        }
        return false;
    }

    public boolean moveRight() {
        int newX = x + 1;
        if (map == null) {
            if (newX < 100) {
                x = newX;
                onMoveSuccess();
                return true;
            }
        } else {
            if (map.canMove(x, y, newX, y)) {
                x = newX;
                onMoveSuccess();
                return true;
            } else {
                onMoveFailed();
            }
        }
        return false;
    }
    
    // 移动成功回调
    private void onMoveSuccess() {
        // 这里可以添加移动成功的响应，比如播放移动音效、更新动画状态等
        // 简化版本：仅在日志中打印
        android.util.Log.d("Character", "Move successful to (" + x + ", " + y + ")");
    }
    
    // 移动失败回调
    private void onMoveFailed() {
        // 这里可以添加移动失败的响应，比如播放碰撞音效、显示碰撞动画等
        // 简化版本：仅在日志中打印
        android.util.Log.d("Character", "Move failed at (" + x + ", " + y + ")");
    }

    // 检查坐标是否在地图范围内
    public boolean isWithinBounds() {
        return x >= 0 && x < 100 && y >= 0 && y < 100;
    }

    // 获取当前坐标字符串
    public String getCoordinates() {
        return "X: " + x + ", Y: " + y;
    }

    // 计算攻击力的方法（示例）
    public int calculateAttack() {
        return strength * 2 + agility / 2;
    }

    // 计算魔法攻击力的方法（示例）
    public int calculateMagicAttack() {
        return intelligence * 2 + spirit / 2;
    }

    // 计算防御力的方法（示例）
    public int calculateDefense() {
        return defense + agility / 3;
    }

    // 计算魔法防御力的方法（示例）
    public int calculateMagicDefense() {
        return spirit + intelligence / 3;
    }

    // 获取位置坐标的方法
    public int[] getPosition() {
        return new int[]{x, y};
    }

    // 自动寻路相关方法
    public void setPath(List<PathFinder.Node> path) {
        this.path = path;
        this.pathIndex = 0;
        this.lastMoveTime = System.currentTimeMillis();
    }
    
    public boolean updateMovement() {
        if (path == null || pathIndex >= path.size()) {
            return false;
        }
        
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastMoveTime < moveSpeed) {
            return true;
        }
        
        // 移动到下一个节点
        PathFinder.Node nextNode = path.get(pathIndex);
        int dx = nextNode.x - x;
        int dy = nextNode.y - y;
        
        boolean moved = false;
        if (dx > 0) {
            moved = moveRight();
        } else if (dx < 0) {
            moved = moveLeft();
        } else if (dy > 0) {
            moved = moveDown();
        } else if (dy < 0) {
            moved = moveUp();
        }
        
        if (moved) {
            pathIndex++;
            lastMoveTime = currentTime;
        }
        
        // 检查是否到达路径终点
        if (pathIndex >= path.size()) {
            path = null;
            return false;
        }
        
        return true;
    }
    
    public boolean isMoving() {
        return path != null && pathIndex < path.size();
    }
    
    public void stopMoving() {
        path = null;
        pathIndex = 0;
    }
    
    public void setMoveSpeed(int speed) {
        this.moveSpeed = speed;
    }
    
    public int getMoveSpeed() {
        return moveSpeed;
    }
    
    @Override
    public String toString() {
        return "Character{" +
                "name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", health=" + health +
                ", mana=" + mana +
                ", strength=" + strength +
                ", defense=" + defense +
                ", agility=" + agility +
                ", intelligence=" + intelligence +
                ", spirit=" + spirit +
                ", x=" + x +
                ", y=" + y +
                '}';
    }
}
