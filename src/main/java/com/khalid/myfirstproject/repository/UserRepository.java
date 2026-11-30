package com.khalid.myfirstproject.repository;

import com.khalid.myfirstproject.entity.JournalEntry;
import com.khalid.myfirstproject.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User, ObjectId> {
    Optional<User> findById();
    User findByUserName(String username);
}
