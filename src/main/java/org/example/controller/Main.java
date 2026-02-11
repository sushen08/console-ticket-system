package org.example.controller;
import org.example.dao.UserDAO;
import org.example.model.User;

import org.example.dao.TicketDAO;
import org.example.model.Ticket;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        UserDAO userDAO = new UserDAO();
        TicketDAO dao = new TicketDAO();

        System.out.println("===== LOGIN =====");
        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        User loggedUser = userDAO.login(username, password);

        if (loggedUser == null) {
            System.out.println("Invalid credentials!");
            return;
        }

        System.out.println("Welcome " + loggedUser.getUsername() +
                " (" + loggedUser.getRole() + ")");



        while (true) {

            System.out.println("\n===== TICKET SYSTEM =====");

            if (loggedUser.getRole().equals("USER")) {  // USER
                System.out.println("1. Create Ticket");
                System.out.println("2. View Tickets");
                System.out.println("3. Exit");
            } else if (loggedUser.getRole().equals("ADMIN")) {
                // ADMIN
                System.out.println("1. View Tickets");
                System.out.println("2. Update Ticket Status");
                System.out.println("3. Delete Ticket");
                System.out.println("4. Exit");
            } else {
                System.out.println("Invalid role selected!");
                return;
            }

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter description: ");
                    String desc = scanner.nextLine();

                    Ticket ticket = new Ticket(title, desc, "OPEN");
                    dao.createTicket(ticket);
                    break;

                case 2:
                    dao.viewTickets();
                    break;

                case 3:
                    System.out.print("Enter Ticket ID: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();

                    if (updateId <= 0) {
                        System.out.println("Invalid ID!");
                        break;
                    }

                    System.out.print("Enter new status: ");
                    String newStatus = scanner.nextLine();

                    dao.updateTicketStatus(updateId, newStatus);
                    break;

                case 4:
                    System.out.print("Enter Ticket ID: ");
                    int deleteId = scanner.nextInt();

                    if (deleteId <= 0) {
                        System.out.println("Invalid ID!");
                        break;
                    }

                    dao.deleteTicket(deleteId);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

