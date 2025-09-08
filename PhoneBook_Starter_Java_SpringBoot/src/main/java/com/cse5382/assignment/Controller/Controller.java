package com.cse5382.assignment.Controller;

import com.cse5382.assignment.Model.PhoneBookEntry;
import com.cse5382.assignment.Service.LogService;
import com.cse5382.assignment.Service.PhoneBookService;
import com.cse5382.assignment.Service.PhoneBookServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
public class Controller {
    @Autowired
    PhoneBookService phoneBookService;
    @Autowired
    LogService logService;
    @GetMapping("/")
    public List<PhoneBookEntry> index() {
        return phoneBookService.list();
    }
    @GetMapping(path = "/phoneBook/list")
    public List<PhoneBookEntry> list(){
        logService.logAction("LIST_VIEW",null);
        return phoneBookService.list();
    }

    @PostMapping(path = "/phoneBook/add")
    public ResponseEntity<?> add(@RequestBody PhoneBookEntry phoneBookEntry){
        logService.logAction("ADD",phoneBookEntry.getName());
        try {
            phoneBookService.add(phoneBookEntry);
        }catch(Exception e){
            return new ResponseEntity<Error>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping(path = "/phoneBook/deleteByName")
    public ResponseEntity<?> deleteByName(@RequestParam String name){
        logService.logAction("DEL_BY_NAME",name);
        try {
            phoneBookService.deleteByName(name);
        }catch(Exception e){
            return new ResponseEntity<Error>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping(path = "/phoneBook/deleteByNumber")
    public ResponseEntity<?> deleteByNumber(@RequestParam String number){
        logService.logAction("DEL_BY_NUMBER",number);
        try {
            phoneBookService.deleteByNumber(number);
        }catch(Exception e){
            return new ResponseEntity<Error>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, @AuthenticationPrincipal OidcUser principal) {
        model.addAttribute("user", principal);
        return "dashboard";
    }

}
