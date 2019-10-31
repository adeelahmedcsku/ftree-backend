package com.nisum.familyTree.controller;

import com.nisum.familyTree.dto.PersonDto;
import com.nisum.familyTree.dto.PersonRelationDto;
import com.nisum.familyTree.model.Person;
import com.nisum.familyTree.model.PersonRelation;
import com.nisum.familyTree.service.FamilyTreeService;
import com.nisum.familyTree.service.PersonRelationService;
import com.nisum.familyTree.service.PersonService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(value = "/familyTree/personRelation")
public class PersonRelationController {


}