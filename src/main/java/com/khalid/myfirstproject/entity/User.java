package com.khalid.myfirstproject.entity;

import lombok.Data;
import lombok.NonNull;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Document(collection = "users")
//Map the whole class to create each instance of class as mongodb document
//collection = "journal_entries" means that the documents(rows) fall in the journal_entries field/column

@Data
public class User {
        @Id
//        describes the Id property must be unique for each document(row).
        private ObjectId id;

        @Indexed(unique = true)
        @NonNull
        private String userName;

        @NonNull
        private String password;

        @DBRef
//        Foreign Key
//        we got object ids/ References of the journal from JournalEntry
//        Basically it linked with JournalEntry Table with this here you can see the object Ids of all the journal entry which the user did. (sirf apne hi journal deksta hai)
        private List<JournalEntry> journalEntries = new ArrayList<>();



}
