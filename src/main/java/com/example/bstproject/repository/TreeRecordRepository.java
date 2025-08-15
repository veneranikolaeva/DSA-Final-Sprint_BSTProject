package com.example.bstproject.repository;

import com.example.bstproject.model.TreeRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TreeRecordRepository extends JpaRepository<TreeRecord, Long> {
    // No need to add methods now; Spring Data provides all basic CRUD
}
