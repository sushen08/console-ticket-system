package org.example.dao;

import org.example.config.DBconnection;
import org.example.model.Ticket;

import java.sql.*;

public class TicketDAO {

    public void createTicket(Ticket ticket) {

        String sql = "INSERT INTO tickets(title, description, status) VALUES (?, ?, ?)";

        try (Connection conn = DBconnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, ticket.getTitle());
            stmt.setString(2, ticket.getDescription());
            stmt.setString(3, ticket.getStatus());

            stmt.executeUpdate();
            System.out.println("Ticket Created Successfully!");

        } catch (Exception e) {
            System.out.println("Error creating ticket: " + e.getMessage());
        }
    }

    public void viewTickets() {

        String sql = "SELECT * FROM tickets";

        try (Connection conn = DBconnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("\n========== ALL TICKETS ==========");

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Title: " + rs.getString("title"));
                System.out.println("Description: " + rs.getString("description"));
                System.out.println("Status: " + rs.getString("status"));
                System.out.println("----------------------------------");
            }

        } catch (Exception e) {
            System.out.println("Error fetching tickets: " + e.getMessage());
        }
    }

    public void updateTicketStatus(int id, String status) {

        String sql = "UPDATE tickets SET status = ? WHERE id = ?";

        try (Connection conn = DBconnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);
            stmt.setInt(2, id);

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Ticket Updated Successfully!");
            } else {
                System.out.println("Ticket Not Found!");
            }

        } catch (Exception e) {
            System.out.println("Error updating ticket: " + e.getMessage());
        }
    }

    public void deleteTicket(int id) {

        String sql = "DELETE FROM tickets WHERE id = ?";

        try (Connection conn = DBconnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Ticket Deleted Successfully!");
            } else {
                System.out.println("Ticket Not Found!");
            }

        } catch (Exception e) {
            System.out.println("Error deleting ticket: " + e.getMessage());
        }
    }

}
