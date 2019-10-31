package com.nisum.familyTree.repository;

import com.nisum.familyTree.model.FamilyTree;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository("familyTreeRepository")
public interface FamilyTreeRepository extends CrudRepository<FamilyTree, Long> {

}