package com.mail_service.mail_service.entity;

import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;

@Node("Draft")
public class DraftEntity {
    @Id
    private String id;
    private String userId;
    private String subject;
    private String body;
    private String to;
    private String bcc;
    private String fileInfo;
}
