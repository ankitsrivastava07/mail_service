package com.mail_service.mail_service.entity;

import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;

@Node("payment")
public class PaymentEntity {
    @Id
    private String id;
}
