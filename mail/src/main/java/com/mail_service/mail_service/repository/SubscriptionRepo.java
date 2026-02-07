package com.mail_service.mail_service.repository;

import com.mail_service.mail_service.entity.SubscriptionEntity;
import org.springframework.data.neo4j.repository.Neo4jRepository;

public interface SubscriptionRepo extends Neo4jRepository<SubscriptionEntity, Long> {
}
