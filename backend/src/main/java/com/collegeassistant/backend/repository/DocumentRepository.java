package com.collegeassistant.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.collegeassistant.backend.entity.Document;

public interface DocumentRepository extends JpaRepository<Document, Long> {
}
