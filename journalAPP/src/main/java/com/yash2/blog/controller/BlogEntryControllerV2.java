package com.yash2.blog.controller;

import com.yash2.blog.entity.BlogEntry;
import com.yash2.blog.service.BlogEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/journal")
public class BlogEntryControllerV2 {

    @Autowired
    private BlogEntryService journalEntryService;

    @GetMapping
    public ResponseEntity<?> getall(){
        List<BlogEntry> all = journalEntryService.getAll();
        if(all != null && !all.isEmpty()){
            return new ResponseEntity<>(all,HttpStatus.OK);

        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<BlogEntry> createEntry(@RequestBody BlogEntry myEntry) {
       try{ myEntry.setDate(LocalDateTime.now());
        journalEntryService.saveEntry(myEntry);
        return new ResponseEntity<>(HttpStatus.CREATED);}
       catch(Exception e){
           return new ResponseEntity<>(HttpStatus.CREATED);
       }
    }

    @GetMapping("/id/{myId}")
    public ResponseEntity<BlogEntry> getJournalEntryById(@PathVariable ObjectId myId) {
        Optional<BlogEntry> journalEntry = journalEntryService.findById(myId);
        return journalEntry.map(entry -> new ResponseEntity<>(entry, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/id/{myId}")
    public ResponseEntity<?> deleteJournalEntryById(@PathVariable ObjectId myId) {
        journalEntryService.deleteById(myId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/id/{id}")
    public ResponseEntity<BlogEntry> updateJournalById(@PathVariable ObjectId id,
                                                       @RequestBody BlogEntry newEntry) {
        Optional<BlogEntry> optionalOld = journalEntryService.findById(id);
        if (optionalOld.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        BlogEntry old = optionalOld.get();
        if (newEntry.getTitle() != null && !newEntry.getTitle().isBlank()) {
            old.setTitle(newEntry.getTitle());
        }
        if (newEntry.getContent() != null && !newEntry.getContent().isBlank()) {
            old.setContent(newEntry.getContent());
        }

        journalEntryService.saveEntry(old);
        return new ResponseEntity<>(old, HttpStatus.OK);
    }
}