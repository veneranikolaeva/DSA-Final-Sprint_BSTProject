package com.example.bstproject;

import com.example.bstproject.service.BinarySearchTree;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BinarySearchTreeTest {

    @Test
    public void testInsertAndSerialize() {
        BinarySearchTree bst = new BinarySearchTree();
        bst.insert(10);
        bst.insert(5);
        bst.insert(15);

        Object json = bst.toJson();

        assertNotNull(json);
        String jsonStr = json.toString();
        assertTrue(jsonStr.contains("10"));
        assertTrue(jsonStr.contains("5"));
        assertTrue(jsonStr.contains("15"));
    }
}