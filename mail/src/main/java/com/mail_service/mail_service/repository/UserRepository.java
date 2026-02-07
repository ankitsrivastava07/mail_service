package com.mail_service.mail_service.repository;

import com.mail_service.mail_service.entity.UserEntity;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<UserEntity, String> {
}
