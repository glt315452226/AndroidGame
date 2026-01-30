package com.example.androidgame;

import java.io.Serializable;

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
    public void moveUp() {
        if (y > 0) {
            y--;
        }
    }

    public void moveDown() {
        if (y < 99) {
            y++;
        }
    }

    public void moveLeft() {
        if (x > 0) {
            x--;
        }
    }

    public void moveRight() {
        if (x < 99) {
            x++;
        }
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
