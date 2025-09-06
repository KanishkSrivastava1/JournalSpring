package com.klaud.journal.controller;


import com.klaud.journal.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/journalV1")
public class JournalController {

    Map<String,JournalEntry> journalEntryMap = new HashMap<>();

    @GetMapping()
    public List<JournalEntry> getAllJournal(){
        return new ArrayList<>(journalEntryMap.values());
    }

    @PostMapping()
    public void addJournal(@RequestBody JournalEntry journalEntry){
        journalEntryMap.put(journalEntry.getId(),journalEntry);
    }
}
