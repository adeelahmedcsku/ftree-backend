package com.nisum.familyTree.repository;

import com.nisum.familyTree.model.PersonContact;
import com.nisum.familyTree.model.UserActivityLog;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("personContactRepository")
public interface PersonContactRepository extends CrudRepository<PersonContact, Long> {

    @Query(value = "select * From person_contact where id =(select person_contact_id from Person where id=?1)",nativeQuery = true)
    List<PersonContact> findPersonContactById(Long personId);

    @Query(value = "select id,email,mobile,tel,website From person_contact where id =(select person_contact_id from Person where id=?1)",nativeQuery = true)
    List<Object[]> findPersonContactByPersonId(Long personId);
}