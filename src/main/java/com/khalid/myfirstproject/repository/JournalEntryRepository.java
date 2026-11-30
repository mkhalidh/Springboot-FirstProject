package com.khalid.myfirstproject.repository;

import com.khalid.myfirstproject.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface JournalEntryRepository extends MongoRepository<JournalEntry, ObjectId> {
    Optional<JournalEntry> findById();
}
