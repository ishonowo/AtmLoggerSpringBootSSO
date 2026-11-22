package com.infinity.app.repo;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Repository;

import com.infinity.app.model.Terminal;

@Repository
public interface TerminalRepo extends JpaRepository<Terminal, Long> {
	public interface TerminalProjection {
	    Long getVendorId();
	    String getVendorName();
	    Long getId();
	    String getTerminalId();
	    String getAtmName();
	    Boolean getOffsite();
	}
	
	@Procedure(procedureName  = "FindAllTerminalsWithNames")
	List<TerminalProjection> findAllTerminalsWithNames();
}