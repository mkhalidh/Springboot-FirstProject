package com.khalid.myfirstproject.services;

import com.khalid.myfirstproject.entity.JournalEntry;
import com.khalid.myfirstproject.entity.User;
import com.khalid.myfirstproject.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;
    @Autowired
    private UserService userService;

    @Transactional
    public  void saveEntry(JournalEntry journalEntry, String userName){
        try{
            User user =  userService.findByUserName(userName);
            JournalEntry saved =  journalEntryRepository.save(journalEntry);
            user.getJournalEntries().add(saved);
//            user.setUserName(null);
            userService.saveEntry(user);
        } catch (Exception e){

            System.out.println(e);
            throw new RuntimeException("An error occured", e);
        }

    }

    public List<JournalEntry> getAll(){
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> getByIds(ObjectId myId){
        return journalEntryRepository.findById();
    }

    public void delById(ObjectId myId, String userName){

        User user = userService.findByUserName(userName);
//        jo user hai usmea journal_entries ka arraylist hoga usmea yeh id dhondo(journal entry jo delete karni hai) and remove kardo agr miljae
        user.getJournalEntries().removeIf(x -> x.getId().equals(myId));
//        user ko update karo
        userService.saveEntry(user);
//        journal table sea bhi delete karo ab
        journalEntryRepository.deleteById(myId);
    }
}

//controller => service => repository extends mongorepository
