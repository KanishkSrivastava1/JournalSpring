package com.klaud.journal.controller;


import com.klaud.journal.entity.JournalEntry;
import com.klaud.journal.service.JournalEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalControllerV2 {


    @Autowired
    JournalEntryService journalEntryService;

    @GetMapping()
    public List<JournalEntry> getAllJournal(){
        return journalEntryService.getAllJournal();
    }

    @PostMapping()
    public void addJournal(@RequestBody JournalEntry journalEntry){
        journalEntryService.saveJournal(journalEntry);
    }
}
