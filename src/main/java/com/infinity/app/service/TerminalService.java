package com.infinity.app.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.infinity.app.dto.TerminalWithNames;
import com.infinity.app.model.Terminal;
import com.infinity.app.repo.TerminalRepo;
import com.infinity.app.repo.TerminalRepo.TerminalProjection;

import jakarta.persistence.EntityNotFoundException;

@Service
public class TerminalService {
	private final TerminalRepo terminalRepo;
	//private final TerminalObjectRepo terminalObjectRepo;

	public TerminalService(TerminalRepo terminalRepo) {
			this.terminalRepo=terminalRepo;
		}

	public Terminal insertTerminal(Terminal terminal) {
		return terminalRepo.save(terminal);
	}
	
	private TerminalWithNames toDto(TerminalProjection t) {
		TerminalWithNames dto = new TerminalWithNames(
				t.getVendorId(),
                t.getVendorName(),
                t.getId(),
                t.getTerminalId(),
                t.getAtmName(),
                t.getOffsite());
		return dto;
	}

	@Transactional(readOnly = true)
	public List<TerminalWithNames> findAllTerminalsWithNames(String terminalId) {
		final String term = terminalId == null ? "" : terminalId.trim();
		
		return terminalRepo.findAllTerminalsWithNames().stream()
             .filter(p -> term.isEmpty()
                    || (p.getTerminalId() != null
                        && p.getTerminalId().contains(term)))
            .map(this::toDto)
            .collect(Collectors.toList());
    }

	public Terminal updateTerminal(TerminalWithNames updatedTerminal) {
		Terminal terminal = terminalRepo.findById(updatedTerminal.getId())
	            .orElseThrow(() -> new EntityNotFoundException("Terminal not found with id: " + updatedTerminal.getId()));
	        
		terminal.setTerminalId(updatedTerminal.getTerminalId());
        terminal.setAtmName(updatedTerminal.getAtmName());
        terminal.setVendorId(updatedTerminal.getVendorId());
        terminal.setOffsite(updatedTerminal.getOffsite());
        
		return terminalRepo.save(terminal);
	}
	


}
