package com.example.bstproject;

import com.example.bstproject.service.BinarySearchTree;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

public class BSTStructureTest {

    @Test
    public void testTreeStructure() {
        BinarySearchTree bst = new BinarySearchTree();
        bst.insert(8);
        bst.insert(3);
        bst.insert(10);
        Object json = bst.toJson();

        assertNotNull(json);
        assertTrue(json instanceof Map);

        Map<?, ?> treeMap = (Map<?, ?>) json;
        assertTrue(treeMap.containsKey("value"));
        assertEquals(8, treeMap.get("value"));

        assertTrue(treeMap.containsKey("left"));
        assertTrue(treeMap.get("left") instanceof Map);
        Map<?, ?> left = (Map<?, ?>) treeMap.get("left");
        assertEquals(3, left.get("value"));

        assertTrue(treeMap.containsKey("right"));
        Map<?, ?> right = (Map<?, ?>) treeMap.get("right");
        assertEquals(10, right.get("value"));
    }
}