package com.ups.Services;

import com.ups.entity.Branch;

import java.util.List;

public interface BranchServiceInterface {

    public Branch createbranch(Branch branch);

    public List<Branch> getAllBranches();

    public Branch getByName(String name);

    public Branch getById(int id) ;

    //public Branch updateBranch(int id, Branch branch);

    public String deleteById(int id);
}
