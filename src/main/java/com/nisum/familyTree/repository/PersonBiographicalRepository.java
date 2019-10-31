package com.nisum.familyTree.repository;

import com.nisum.familyTree.dto.PersonBiographicalDto;
import com.nisum.familyTree.model.PersonBiographical;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("personBiographicalRepository")
public interface PersonBiographicalRepository extends CrudRepository<PersonBiographical, Long> {

    @Query(value = "select * From person_biographical where id =(select person_biographical_id from Person where id=?1)",nativeQuery = true)
    List<PersonBiographical> findPersonBiographicalById(Long personId);

    @Query(value = "select id,bionotes,birthplace,company,interests,profession From person_biographical where id =(select person_biographical_id from Person where id=?1)",nativeQuery = true)
    List<Object[]> findPersonBiographicalByPersonId(Long personId);

    @Query(value = "select * From person_biographical where id=?1",nativeQuery = true)
    PersonBiographical findPersonBiographicalByBioId(Long id);
}