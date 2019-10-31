package com.nisum.familyTree.service;

import com.nisum.familyTree.model.FamilyTree;
import com.nisum.familyTree.model.PersonRelation;
import com.nisum.familyTree.repository.PersonRelationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("personRelationService")
public class PersonRelationService {

	private PersonRelationRepository personRelationRepository;

	@Autowired
	public PersonRelationService(PersonRelationRepository personRelationRepository) {
		this.personRelationRepository = personRelationRepository;
	}
	
	public PersonRelation save(PersonRelation personRelation) {
		return personRelationRepository.save(personRelation);
	}

	public List<PersonRelation> findPersonRelationByFamilyTree(FamilyTree familyTree) {
		return personRelationRepository.findPersonRelationByFamilyTree(familyTree);
	}

	public List<Object[]> findRelationByFamilyTreeId(Long familyTreeId) {
		return personRelationRepository.findRelationByFamilyTreeId(familyTreeId);
	}
}