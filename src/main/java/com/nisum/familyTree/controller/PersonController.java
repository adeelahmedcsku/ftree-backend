package com.nisum.familyTree.controller;

import com.nisum.familyTree.dto.*;
import com.nisum.familyTree.model.*;
import com.nisum.familyTree.service.*;
import com.nisum.familyTree.util.PersonUtil;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(value = "/familyTree/person")
public class PersonController {


}