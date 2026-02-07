package com.mail_service.mail_service.repository;

import com.mail_service.mail_service.entity.CategoryEntity;
import org.springframework.data.neo4j.repository.Neo4jRepository;

public interface CategoryRepo extends Neo4jRepository<CategoryEntity, Long> {
}
