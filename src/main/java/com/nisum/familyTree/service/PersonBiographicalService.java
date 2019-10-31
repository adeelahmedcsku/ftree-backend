package com.nisum.familyTree.service;

import com.nisum.familyTree.dto.PersonBiographicalDto;
import com.nisum.familyTree.model.PersonBiographical;
import com.nisum.familyTree.repository.PersonBiographicalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("personBiographicalService")
public class PersonBiographicalService {

    @Autowired
    private PersonBiographicalRepository personBiographicalRepository;

    public PersonBiographicalService(PersonBiographicalRepository personBiographicalRepository) {
        this.personBiographicalRepository = personBiographicalRepository;
    }

    public List<PersonBiographical> findPersonBiographicalById(Long personId){
        return personBiographicalRepository.findPersonBiographicalById(personId);
    }

    public List<Object[]> findPersonBiographicalByPersonId(Long personId){
        return personBiographicalRepository.findPersonBiographicalByPersonId(personId);
    }

    public PersonBiographical save(PersonBiographical personBiographical) {
        return personBiographicalRepository.save(personBiographical);
    }

   public PersonBiographical findPersonBiographicalByBioId(Long id)
   {
        return personBiographicalRepository.findOne(id);
   }
}
