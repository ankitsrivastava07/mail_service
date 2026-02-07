package com.mail_service.mail_service.repository;

import com.mail_service.mail_service.entity.PaymentEntity;
import org.springframework.data.neo4j.repository.Neo4jRepository;

public interface PaymentRepo extends Neo4jRepository<PaymentEntity,Long> {
}
