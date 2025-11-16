package com.ups.Services;

import com.ups.entity.Branch;
import com.ups.repository.BranchRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BranchServices implements BranchServiceInterface {

    @Autowired
    BranchRepo branchRepo;
    public Branch createbranch(Branch branch) {
        return branchRepo.save(branch);
    }

    public List<Branch> getAllBranches() {
        return branchRepo.findAll();
    }

    public Branch getByName(String name) {
        return branchRepo.findByBranchName(name);
    }

    public Branch getById(int id) {
        return branchRepo.findById(id).get();
    }



    public String deleteById(int id) {
        if(branchRepo.findById(id).isEmpty())
        {
            return "No Data Found";
        }
        branchRepo.deleteById(id);
        return "Process Done";
    }
}
