package com.ups.controller;

import com.ups.Services.BranchServices;
import com.ups.entity.Branch;
import com.ups.entity.Employee;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/branch")
public class BranchController {
    @Autowired
    BranchServices branchServices;

    @PostMapping("/create")
    public Branch createEmployee(@Valid @RequestBody Branch branch) {
        return branchServices.createbranch(branch);
    }


    @GetMapping("/getall")
    public List<Branch> getAllBranches() {
        return branchServices.getAllBranches();
    }

    @GetMapping("/getbyName/{name}")
    public Branch getByName(@PathVariable String name)
    {
        return branchServices.getByName(name);
    }

    @GetMapping("/getbyId/{id}")
    public Branch getById(@PathVariable int id) {
        return branchServices.getById(id);
    }


//    @PutMapping("/update/{id}")
//    public Branch updateBranch(@PathVariable int id, @RequestBody Branch branch) {
//        return BranchServices.updateBranch(id, branch);
//    }


    @DeleteMapping("/delete/{id}")
    public String deleteById(@PathVariable int id) {
        return branchServices.deleteById(id);
    }

}
