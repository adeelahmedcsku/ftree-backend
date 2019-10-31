package com.nisum.familyTree.repository;

import com.nisum.familyTree.model.FamilyTree;
import com.nisum.familyTree.model.PersonRelation;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("personRelationRepository")
public interface PersonRelationRepository extends CrudRepository<PersonRelation, Long> {

    List<PersonRelation> findPersonRelationByFamilyTree(FamilyTree familyTree);

    @Query(value="select * from person_relationship where family_tree_id=?1",nativeQuery = true)
    List<Object[]> findRelationByFamilyTreeId(Long family_tree_id);
}