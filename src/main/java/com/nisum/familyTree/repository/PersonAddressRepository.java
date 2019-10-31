package com.nisum.familyTree.repository;

import com.nisum.familyTree.model.PersonAddress;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("personAddressRepository")
public interface PersonAddressRepository extends CrudRepository<PersonAddress, Long> {

    @Query("SELECT u from PersonAddress u order by u.createdDate desc")
    List<PersonAddress> findAllPersonAddress();


}