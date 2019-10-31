package com.nisum.familyTree.repository;

import com.nisum.familyTree.model.Person;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("personRepository")
public interface PersonRepository extends CrudRepository<Person, Long> {

    @Query(value="select p.id,p.first_name as firstName ,p.last_name as lastName, p.birth_day as birthDay ,  p.birth_month as birthMonth,p.birth_year as birthYear, p.death_day as deathDay ,p.death_month as deathMonth ,p.death_year as deathYear, p.family_tree_id,p.gender as gender,p.lpost as lpost, p.tpost as tpost,p.nodeid as nodeid, p.person_address_id, p.person_biographical_id,p.person_contact_id,p.photourl as photourl,p.is_approved as isApproved , p.isliving as isliving  ,p.user_id,p.created_by from Person p where  p.family_tree_id=?1",nativeQuery = true)
    List<Object[]> findPersonByFamilyTreeId(Long family_tree_id);

    Person findPersonByNodeid(String nodeid);
}