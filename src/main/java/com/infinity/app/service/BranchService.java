package com.infinity.app.service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.infinity.app.dto.BranchWithName;
//import com.infinity.app.dto.TerminalWithNames;
import com.infinity.app.model.BranchInfo;
//import com.infinity.app.model.Terminal;
import com.infinity.app.repo.BranchRepo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Service
public class BranchService {
	
	private final BranchRepo branchRepo;
	
	@PersistenceContext
    private EntityManager entityManager;
	
	public BranchService(BranchRepo branchRepo) {
		this.branchRepo = branchRepo;
	}
	
	@Transactional(readOnly = true)
	public List<BranchWithName> findAllBranchesWithNames(String solId, String branchName,String branchAddress, String area, String state){
		
		return branchRepo.findAllBranchesWithNames()
				.stream()
				.filter(p -> matches(p.getSolId(), solId))
	            .filter(p -> matches(p.getBranchName(), branchName))
	            .filter(p -> matches(p.getPhysicalAddress(), branchAddress))
	            .filter(p -> matches(p.getArea(), area))
	            .filter(p -> matches(p.getState(), state))
	            //.map(this::toDto)
				.map(projection -> new BranchWithName(
						projection.getId(),
						projection.getRegionId(),
						projection.getRegionName(),
						projection.getBranchEmail(),
						projection.getBranchName(),
						projection.getPhysicalAddress(),
						projection.getSolId(),
						projection.getArea(),
						projection.getState()))
				.collect(Collectors.toList());
	}

	/** True when the filter is empty, or the value contains it (case-insensitive). */
	private static boolean matches(String value, String filter) {
	    if (filter == null || filter.isBlank()) return true;
	    return value != null
	            && value.toUpperCase().contains(filter.trim().toUpperCase());
	}
	
	@Transactional(readOnly = true)
    public Boolean findSol(String solId) {
        StoredProcedureQuery query = entityManager
            .createStoredProcedureQuery("ExistsBySolId")
            .registerStoredProcedureParameter("solId", String.class, ParameterMode.IN)
            .registerStoredProcedureParameter("bool", Boolean.class, ParameterMode.OUT)
            .setParameter("solId", solId);
        
        query.execute();
        
        Boolean result = (Boolean) query.getOutputParameterValue("bool");
        return result != null ? result : false;
    }
	

	public BranchInfo insertBranch(BranchInfo branch) {
		return branchRepo.save(branch);
	}

	public BranchInfo updateBranch(BranchWithName updatedBranch) {
			BranchInfo branch = branchRepo.findById(updatedBranch.getId())
		            .orElseThrow(() -> new EntityNotFoundException("Branch not found with id: " + updatedBranch.getId()));
		        
			branch.setRegionId(updatedBranch.getRegionId());
			branch.setBranchEmail(updatedBranch.getBranchEmail());
			branch.setBranchName(updatedBranch.getBranchName());
			branch.setPhysicalAddress(updatedBranch.getPhysicalAddress());
			branch.setSolId(updatedBranch.getSolId());
			branch.setState(updatedBranch.getState());
			branch.setArea(updatedBranch.getArea());
			
			return branchRepo.save(branch);
		
		
	}

}
