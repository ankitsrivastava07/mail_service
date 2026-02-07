package com.mail_service.mail_service.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;

@Getter
@Setter
@Node("users")
public class UserEntity {
    @Id
    private String id;
    private String name;
    private String email;
    private String password;
    private String role;
    private String phone;
    private String username;
}
