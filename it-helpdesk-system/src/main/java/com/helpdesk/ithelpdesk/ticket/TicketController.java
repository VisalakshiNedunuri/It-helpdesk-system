package com.helpdesk.ithelpdesk.ticket;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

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


	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
