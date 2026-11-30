package com.khalid.myfirstproject.controller;


import com.khalid.myfirstproject.entity.JournalEntry;
import com.khalid.myfirstproject.entity.User;
import com.khalid.myfirstproject.services.JournalEntryService;
import com.khalid.myfirstproject.services.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/journal")
public class JournalEntityControllerV2 {

    @Autowired
    private JournalEntryService journalEntryService;

    @Autowired
    private UserService userService;

    @Autowired
    private org.springframework.data.mongodb.core.MongoTemplate mongoTemplate;
    @GetMapping("/db-check")
    public String checkDatabaseConnection() {
        return mongoTemplate.getDb().getName();
    }


    @GetMapping({"userName"})
    public ResponseEntity<?> getAll(@PathVariable String userName){

        User user = userService.findByUserName(userName);
        List<JournalEntry> all =  user.getJournalEntries();
        if(all != null && !all.isEmpty()){
            return new ResponseEntity<>(all,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }



    @PostMapping("{userName}")
//    JournalEntry is the type and myEntry is the object/instance for the JournalEntry class
//    myEntry has all the methods and datafields
    public  ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry myEntry, @PathVariable String userName){

        try {

            myEntry.setDate(LocalDateTime.now());
            journalEntryService.saveEntry(myEntry, userName);

            return new ResponseEntity<>(myEntry, HttpStatus.CREATED);

        }catch (Exception e){
        return  new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }

    @GetMapping("id/{myId}")
    public ResponseEntity<Optional<JournalEntry>> getById(@PathVariable ObjectId myId){

        Optional<JournalEntry> journalEntry = journalEntryService.getByIds(myId);
        if(journalEntry.isPresent()){
            return new ResponseEntity<>(journalEntryService.getByIds(myId), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("id/{userName}/{myId}")
    public ResponseEntity<?> delById(@PathVariable ObjectId myId, @PathVariable String userName){
         journalEntryService.delById(myId, userName);


         return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @PutMapping("id/{myId}")
    public JournalEntry updateEntry(@PathVariable Long myId, @RequestBody JournalEntry entry){
        return null;

    }
}
