package com.helpdesk.ithelpdesk.ticket;

import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class TicketService {
	
	 private final TicketRepository ticketRepository;

	 public TicketService(TicketRepository ticketRepository) {
		this.ticketRepository = ticketRepository;
	 }
	 
	 public Ticket createTicket(Ticket ticket) {
		 return ticketRepository.save(ticket);
	 }
	 
	 public List<Ticket> getAllTickets() {
		    return ticketRepository.findAll();
		}
	 
	 public Ticket getTicketById(Long id) {
		    return ticketRepository.findById(id)
		            .orElseThrow(() -> new RuntimeException("Ticket not found"));
		}
	 
	 public Ticket updateTicket(Long id, Ticket updatedTicket) {
		    Ticket existingTicket = ticketRepository.findById(id)
		            .orElseThrow(() -> new RuntimeException("Ticket not found"));

		    existingTicket.setTitle(updatedTicket.getTitle());
		    existingTicket.setDescription(updatedTicket.getDescription());
		    existingTicket.setStatus(updatedTicket.getStatus());
		    existingTicket.setPriority(updatedTicket.getPriority());

		    return ticketRepository.save(existingTicket);
		}

    public void deleteTicket(Long id) {
    	Ticket ticket = ticketRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Ticket not found"));

        ticketRepository.delete(ticket);
       }

	 
	 
	 

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
