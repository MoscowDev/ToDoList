package com.Moscow.ToDoList.data.repositories;

import com.Moscow.ToDoList.data.models.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String> {
    User findByEmail(String email);
}
