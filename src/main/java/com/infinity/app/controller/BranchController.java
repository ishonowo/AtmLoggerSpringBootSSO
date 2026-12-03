package com.infinity.app.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.infinity.app.dto.BranchWithName;
//import com.infinity.app.dto.TerminalWithNames;
import com.infinity.app.model.BranchInfo;
//import com.infinity.app.model.Terminal;
import com.infinity.app.service.BranchService;

@RestController
@RequestMapping("/atm/database/api/branches")
public class BranchController {
	
	private final BranchService branchService;
	
	public BranchController(BranchService branchService) {
		this.branchService=branchService;
	}
	
	@GetMapping
	public ResponseEntity<List<BranchWithName>>
	findAllBranchObject(@RequestParam(required = false) String solId,
	        @RequestParam(required = false) String branchName,
	        @RequestParam(required = false) String branchAddress,
	        @RequestParam(required = false) String area,
	        @RequestParam(required = false) String state){
		List<BranchWithName> branches = branchService.findAllBranchesWithNames(solId,branchName,branchAddress,area,state);
		System.out.println(branches);
		return ResponseEntity.ok(branches);
	}
	
	@GetMapping("/sol/validate/{solId}")
	public ResponseEntity<Boolean>
	findSol(@PathVariable String solId){
		Boolean solFound=branchService.findSol(solId);
		System.out.println("Sol was: "+solFound);
		return ResponseEntity.ok(solFound);
	}
	
	@PostMapping
    public ResponseEntity<BranchInfo> insertBranch(@RequestBody BranchInfo branch) {
    	BranchInfo savedBranch = branchService.insertBranch(branch);
        return ResponseEntity.ok(savedBranch);
    }
	
	@PutMapping
    public ResponseEntity<BranchInfo> updateVendor(@RequestBody BranchWithName updatedBranch) {
        return ResponseEntity.ok((BranchInfo)branchService.updateBranch(updatedBranch));
    }

}
