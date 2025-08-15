package com.example.bstproject;

import com.example.bstproject.repository.TreeRecordRepository;
import com.example.bstproject.model.TreeRecord;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
public class TreeRepositoryTest {

    @Autowired
    private TreeRecordRepository repo;

    @Test
    public void testSaveAndRetrieve() {
        TreeRecord record = new TreeRecord("1,2,3", "{\"value\":1}");
        repo.save(record);
        assertThat(repo.findById(record.getId())).isPresent();
    }
}