//package com.khalid.myfirstproject.controller;
//
//
//import com.khalid.myfirstproject.entity.JournalEntry;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/_journal")
//public class JournalEntityController {
//
//
////    Database in the form of hashmap (1, obj{id,title,content})
//    private Map<Long, JournalEntry> journalEntries = new HashMap<>();
//
//    @GetMapping
//    public  ArrayList<JournalEntry> getAll(){
//        return  new ArrayList<>(journalEntries.values());
//    }
//    @PostMapping
////    JournalEntry is the type and myEntry is the object/instance for the JournalEntry class
////    myEntry has all the methods and datafields
//    public  Boolean createEntry(@RequestBody JournalEntry myEntry){
//
//        journalEntries.put(myEntry.getId() , myEntry);
//        return true;
//    }
//
//    @GetMapping("id/{myId}")
//    public JournalEntry getById(@PathVariable Long myId){
//        return journalEntries.get(myId);
//    }
//
//    @DeleteMapping("id/{myId}")
//    public JournalEntry delById(@PathVariable Long myId){
//        return journalEntries.remove(myId);
//    }
//
//
//    @PutMapping("id/{myId}")
//    public JournalEntry updateEntry(@PathVariable Long myId, @RequestBody JournalEntry entry){
//        return journalEntries.put(myId,entry);
//
//    }
//}
