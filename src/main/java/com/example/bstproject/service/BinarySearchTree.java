package com.example.bstproject.service;

import com.example.bstproject.model.TreeNode;
import java.util.LinkedHashMap;
import java.util.Map;

public class BinarySearchTree {
    private TreeNode root;

    public void insert(int value) {
        root = insertRec(root, value);
    }

    private TreeNode insertRec(TreeNode node, int value) {
        if (node == null) {
            return new TreeNode(value);
        }
        if (value < node.value) {
            node.left = insertRec(node.left, value);
        } else {
            node.right = insertRec(node.right, value);
        }
        return node;
    }

    /**
     * Convert the entire BST into a nested Map structure
     * Suitable for JSON serialization
     */
    public Map<String, Object> toJson() {
        return nodeToMap(root);
    }

    /**
     * Helper recursive method to convert a node to a nested Map
     */
    private Map<String, Object> nodeToMap(TreeNode node) {
        if (node == null) {
            return null;
        }
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("value", node.value);
        map.put("left", nodeToMap(node.left));
        map.put("right", nodeToMap(node.right));
        return map;
    }
}