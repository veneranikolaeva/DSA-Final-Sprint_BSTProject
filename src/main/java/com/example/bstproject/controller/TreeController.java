package com.example.bstproject.controller;

import com.example.bstproject.model.TreeRecord;
import com.example.bstproject.repository.TreeRecordRepository;
import com.example.bstproject.service.BinarySearchTree;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class TreeController {

    private static final ObjectMapper mapper = new ObjectMapper();

    @Autowired
    private TreeRecordRepository repository;

    /**
     * Process input numbers: build BST, serialize to JSON string, store in DB.
     */
    @PostMapping("/process-numbers")
    public ResponseEntity<?> processNumbers(@RequestBody Map<String, String> payload) {
        String input = payload.get("numbers");
        if (input == null || input.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Collections.singletonMap("error", "Input numbers are required."));
        }

        String[] parts = input.trim().split("[,\\s]+"); // comma or whitespace separator
        BinarySearchTree bst = new BinarySearchTree();
        List<Integer> inputValues = new ArrayList<>();

        try {
            for (String p : parts) {
                int num = Integer.parseInt(p);
                bst.insert(num);
                inputValues.add(num);
            }
        } catch (NumberFormatException e) {
            return ResponseEntity.badRequest().body(Collections.singletonMap("error", "Invalid number in input."));
        }

        // Serialize BST to JSON string
        try {
            Object jsonMap = bst.toJson();
            String jsonString = mapper.writeValueAsString(jsonMap);

            String inputStr = String.join(",", inputValues.stream().map(String::valueOf).toArray(String[]::new));
            TreeRecord record = new TreeRecord(inputStr, jsonString);
            repository.save(record);

            return ResponseEntity.ok(jsonMap); // send object for frontend visualization
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Collections.singletonMap("error", "Serialization error."));
        }
    }

    /**
     * Retrieve all previous tree records.
     */
    @GetMapping("/previous-trees")
    public ResponseEntity<List<TreeRecord>> getPreviousTrees() {
        List<TreeRecord> trees = repository.findAll();
        return ResponseEntity.ok(trees);
    }
}