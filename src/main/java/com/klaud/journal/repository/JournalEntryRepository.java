package com.klaud.journal.repository;

import com.klaud.journal.entity.JournalEntry;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

@Component
public interface JournalEntryRepository extends MongoRepository<JournalEntry,String> {

}
