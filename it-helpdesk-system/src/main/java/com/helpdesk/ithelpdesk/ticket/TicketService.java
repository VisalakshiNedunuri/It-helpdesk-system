package com.helpdesk.ithelpdesk.ticket;

import org.springframework.stereotype.Service;

@Service
public class TicketService {
	
	 private final TicketRepository ticketRepository;

	 public TicketService(TicketRepository ticketRepository) {
		this.ticketRepository = ticketRepository;
	 }
	 
	 public Ticket createTicket(Ticket ticket) {
		 return ticketRepository.save(ticket);
	 }

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
