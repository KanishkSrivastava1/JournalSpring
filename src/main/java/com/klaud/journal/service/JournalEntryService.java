package com.klaud.journal.service;

import com.klaud.journal.entity.JournalEntry;
import com.klaud.journal.repository.JournalEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    public List<JournalEntry> getAllJournal(){
        return journalEntryRepository.findAll();
    }

    public void saveJournal(JournalEntry journalEntry){
        journalEntryRepository.save(journalEntry);
    }
}
