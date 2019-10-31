package com.nisum.familyTree.repository;

import com.nisum.familyTree.model.SupportEmail;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;

@Repository("supportEmailRepository")
public interface SupportEmailRepository extends CrudRepository<SupportEmail, Long> {

    SupportEmail findFirstByOrderByIdAsc();
}
