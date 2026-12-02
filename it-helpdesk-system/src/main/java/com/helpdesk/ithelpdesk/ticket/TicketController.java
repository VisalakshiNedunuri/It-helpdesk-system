package com.helpdesk.ithelpdesk.ticket;

import org.springframework.web.bind.annotation.CrossOrigin;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.PathVariable;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/tickets")
public class TicketController {
	
	private final TicketService ticketService;
	
	public TicketController(TicketService ticketService) {
	    this.ticketService = ticketService;
	}
	@PostMapping
    public Ticket createTicket(@RequestBody Ticket ticket) {
		return ticketService.createTicket(ticket);
    }
	
	@GetMapping
	public List<Ticket> getAllTickets() {
	    return ticketService.getAllTickets();
	}
	
	@GetMapping("/{id}")
	public Ticket getTicketById(@PathVariable Long id) {
	    return ticketService.getTicketById(id);
	}
	
	@PutMapping("/{id}")
	public Ticket updateTicket(
	        @PathVariable Long id,
	        @RequestBody Ticket ticket) {
	    return ticketService.updateTicket(id, ticket);
	}
	

   @DeleteMapping("/{id}")
   public void deleteTicket(@PathVariable Long id) {
	   ticketService.deleteTicket(id);
   }

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
