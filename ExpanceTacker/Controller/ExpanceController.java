package com.ExpanceTacker.ExpanceTacker.Controller;


import com.ExpanceTacker.ExpanceTacker.DTO.ExpanceDTO;
import com.ExpanceTacker.ExpanceTacker.Entity.ExpanceEntity;
import com.ExpanceTacker.ExpanceTacker.Service.ExpanceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/expances")
public class ExpanceController {

    private final ExpanceService expanceService;

    public ExpanceController(ExpanceService expanceService) {
        this.expanceService = expanceService;
    }

    @GetMapping

    public List<ExpanceDTO> getAllExpance(){

        return expanceService.getAllExpance();

    }

    @PostMapping



    public ResponseEntity<ExpanceDTO> createExpance(@RequestBody ExpanceDTO expanceDTO){

        ExpanceDTO createdExpance = expanceService.createExpaance(expanceDTO);
        return new ResponseEntity<>(createdExpance, HttpStatus.CREATED);
    }

}
