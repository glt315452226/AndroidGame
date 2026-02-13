package com.example.androidgame;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PathFinder {
    private Map map;
    private static final int DIAGONAL_COST = 14;
    private static final int STRAIGHT_COST = 10;
    
    public PathFinder(Map map) {
        this.map = map;
    }
    
    public List<Node> findPath(int startX, int startY, int goalX, int goalY) {
        List<Node> openSet = new ArrayList<>();
        List<Node> closedSet = new ArrayList<>();
        
        Node startNode = new Node(startX, startY, 0, calculateHeuristic(startX, startY, goalX, goalY), null);
        openSet.add(startNode);
        
        while (!openSet.isEmpty()) {
            // 找到f值最小的节点
            Node currentNode = Collections.min(openSet, Comparator.comparingInt(node -> node.f));
            
            // 到达目标
            if (currentNode.x == goalX && currentNode.y == goalY) {
                return reconstructPath(currentNode);
            }
            
            openSet.remove(currentNode);
            closedSet.add(currentNode);
            
            // 检查相邻节点
            for (int y = -1; y <= 1; y++) {
                for (int x = -1; x <= 1; x++) {
                    // 跳过当前节点
                    if (x == 0 && y == 0) continue;
                    
                    // 跳过对角线移动（简化版）
                    if (x != 0 && y != 0) continue;
                    
                    int neighborX = currentNode.x + x;
                    int neighborY = currentNode.y + y;
                    
                    // 检查是否在地图范围内
                    if (neighborX < 0 || neighborX >= map.getWidth() || neighborY < 0 || neighborY >= map.getHeight()) {
                        continue;
                    }
                    
                    // 检查是否可通行
                    if (!map.isPassable(neighborX, neighborY)) {
                        continue;
                    }
                    
                    // 检查是否在closedSet中
                    boolean inClosedSet = false;
                    for (Node node : closedSet) {
                        if (node.x == neighborX && node.y == neighborY) {
                            inClosedSet = true;
                            break;
                        }
                    }
                    if (inClosedSet) {
                        continue;
                    }
                    
                    // 计算g值
                    int gCost = currentNode.g + STRAIGHT_COST;
                    
                    // 检查是否在openSet中
                    Node neighborNode = null;
                    for (Node node : openSet) {
                        if (node.x == neighborX && node.y == neighborY) {
                            neighborNode = node;
                            break;
                        }
                    }
                    
                    if (neighborNode == null) {
                        // 创建新节点
                        neighborNode = new Node(neighborX, neighborY, gCost, calculateHeuristic(neighborX, neighborY, goalX, goalY), currentNode);
                        openSet.add(neighborNode);
                    } else if (gCost < neighborNode.g) {
                        // 更新节点
                        neighborNode.g = gCost;
                        neighborNode.f = gCost + neighborNode.h;
                        neighborNode.parent = currentNode;
                    }
                }
            }
        }
        
        // 没有找到路径
        return null;
    }
    
    private int calculateHeuristic(int x1, int y1, int x2, int y2) {
        // 曼哈顿距离
        return STRAIGHT_COST * (Math.abs(x1 - x2) + Math.abs(y1 - y2));
    }
    
    private List<Node> reconstructPath(Node currentNode) {
        List<Node> path = new ArrayList<>();
        while (currentNode != null) {
            path.add(currentNode);
            currentNode = currentNode.parent;
        }
        Collections.reverse(path);
        return path;
    }
    
    public static class Node {
        public int x;
        public int y;
        public int g; // 从起点到当前节点的代价
        public int h; // 从当前节点到目标的估计代价
        public int f; // 总代价 f = g + h
        public Node parent;
        
        public Node(int x, int y, int g, int h, Node parent) {
            this.x = x;
            this.y = y;
            this.g = g;
            this.h = h;
            this.f = g + h;
            this.parent = parent;
        }
    }
}
