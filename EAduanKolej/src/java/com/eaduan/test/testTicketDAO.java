package com.eaduan.test;

import com.eaduan.dao.TicketDAO;
import com.eaduan.model.TicketBean;

public class testTicketDAO {

    public static void main(String[] args) {

        TicketDAO dao = new TicketDAO();

        // Create temporary ticket
        TicketBean ticket = new TicketBean();

        String title = "Test Progress ?";

        ticket.setTitle(title);
        ticket.setDescription("Testing In Progress status");
        ticket.setStudentId(3);
        ticket.setCategoryId(1);

        String result = dao.createTicket(ticket);

        if (!"SUCCESS".equals(result)) {
            System.out.println(result);
            return;
        }

        for (TicketBean t : dao.getTicketsByStudentId(3)) {

            if (title.equals(t.getTitle())) {

                int ticketId = t.getTicketId();

                result = dao.updateTicketStatus(ticketId, 1, 2);

                System.out.println("Update Result: " + result);

                TicketBean updated = dao.getTicketById(ticketId);

                if (updated != null) {
                    System.out.println("Status ID: " + updated.getStatusId());
                    System.out.println("Technician ID: " + updated.getTechnicianId());
                    System.out.println("Date Solve: " + updated.getDateSolve());
                }

                System.out.println("Delete Test Ticket: "
                        + dao.deleteTicket(ticketId));

                break;
            }
        }
    }
}