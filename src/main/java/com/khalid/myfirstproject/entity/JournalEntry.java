package com.khalid.myfirstproject.entity;

import lombok.*;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Date;


@Document(collection = "journal_entries")
//Map the whole class to create each instance of class as mongodb document
//collection = "journal_entries" means that the documents(rows) fall in the journal_entries field/column

@Data
@NoArgsConstructor
public class JournalEntry {
        @Id
//        describes the Id property must be unique for each document(row).
        private ObjectId id;

        @NonNull
        private String title;
        private String content;
        private LocalDateTime date;


}
