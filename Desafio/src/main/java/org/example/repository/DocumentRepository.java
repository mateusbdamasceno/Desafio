package org.example.repository;

import org.example.bean.Document;
import org.example.bean.DocumentStatusEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;

@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {

    Page<Document> findByTitleContainingIgnoreCaseAndStatus(
            String title,
            DocumentStatusEnum status,
            Pageable pageable
    );
}
