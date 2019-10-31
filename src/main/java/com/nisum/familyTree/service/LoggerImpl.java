package com.nisum.familyTree.service;

import com.nisum.familyTree.model.LogEntry;
import com.nisum.familyTree.repository.LoggerEntryRepository;
import org.springframework.stereotype.Component;

/**
 * Created by msabir on 8/29/2018.
 */
@Component
public class LoggerImpl implements Logger {

    private LoggerEntryRepository loggerEntryRepository;

    public LoggerImpl(LoggerEntryRepository loggerEntryRepository) {
        this.loggerEntryRepository = loggerEntryRepository;
    }

    public long log(Throwable ex) {
        LogEntry entry = new LogEntry();
        entry.setDescription(ex.getMessage());
        loggerEntryRepository.save(entry);
        return entry.getId();
    }
}
