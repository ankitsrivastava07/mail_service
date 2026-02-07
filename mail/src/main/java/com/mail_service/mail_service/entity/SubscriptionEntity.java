package com.mail_service.mail_service.entity;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;

@Getter
@Setter
@Node("subscription")
public class SubscriptionEntity {
    @Id
    private String id;
    private String userId;
    private Integer mailsLeftCount;
    private Boolean active;
    private Date issueDate;
    private Date expiryDate;
    private String createdBy;
    private Date createdAt;
    private String updatedBy;
    private Date updatedAt;
    private String subscriptionCode;
    private CategoryEntity category;
    private PaymentEntity payment;

}