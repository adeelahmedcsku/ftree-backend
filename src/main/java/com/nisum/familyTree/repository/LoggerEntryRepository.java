package com.nisum.familyTree.repository;

import com.nisum.familyTree.model.LogEntry;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository("loggerEntryRepository")
public interface LoggerEntryRepository extends CrudRepository<LogEntry, Long> {

}