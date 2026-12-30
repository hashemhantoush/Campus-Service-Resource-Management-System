package Project;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        RequestManager manager = new RequestManager();

        int choice = 0;

        while (choice != 8) {

            System.out.println("Campus Service and Resource Managment System (CSRMS)");
            System.out.println("1. Create a new request");
            System.out.println("2. Display all requests");
            System.out.println("3. Search for a request by ID");
            System.out.println("4. Search requests");
            System.out.println("5. Update request status");
            System.out.println("6. Cancel a request");
            System.out.println("7. Display request summary");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {

                System.out.println("1. Room Booking");
                System.out.println("2. Equipment Loan");
                System.out.println("3. Technical Support");

                System.out.print("Choose request type: ");
                int type = input.nextInt();
                input.nextLine();

                if (type >= 1 && type <= 3) {

                    System.out.print("Enter request ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter requester name: ");
                    String name = input.nextLine();

                    System.out.print("Enter description: ");
                    String description = input.nextLine();

                    System.out.print("Enter submission date: ");
                    String date = input.nextLine();

                    System.out.print("Enter priority (LOW/MEDIUM/HIGH): ");
                    String priority = input.nextLine();

                    if (name.equals("") || description.equals("")
                            || date.equals("") || isValidPriority(priority) == false) {

                        System.out.println("Invalid information. Request was not created.");
                    }

                    else if (type == 1) {

                        System.out.print("Enter room name: ");
                        String room = input.nextLine();

                        System.out.print("Enter booking date: ");
                        String bookingDate = input.nextLine();

                        System.out.print("Enter start time as a number (e.g. 900 or 2006): ");
                        int startTime = input.nextInt();

                        System.out.print("Enter duration in minutes: ");
                        int duration = input.nextInt();
                        input.nextLine();

                        if (room.equals("") || bookingDate.equals("")
                                || isValidTime(startTime) == false || duration <= 0) {

                            System.out.println("Invalid room booking information.");
                        } else {

                            RoomBookingRequest request =
                                    new RoomBookingRequest(id, name, description,
                                            date, priority, room, bookingDate,
                                            startTime, duration);

                            manager.addRequest(request);
                        }
                    }

                    else if (type == 2) {

                        System.out.print("Enter equipment name: ");
                        String equipment = input.nextLine();

                        System.out.print("Enter loan date: ");
                        String loanDate = input.nextLine();

                        System.out.print("Enter return date: ");
                        String returnDate = input.nextLine();

                        if (equipment.equals("") || loanDate.equals("")
                                || returnDate.equals("")) {

                            System.out.println("Invalid equipment loan information.");
                        } else {

                            EquipmentLoanRequest request =
                                    new EquipmentLoanRequest(id, name, description,
                                            date, priority, equipment,
                                            loanDate, returnDate);

                            manager.addRequest(request);
                        }
                    }

                    else if (type == 3) {

                        System.out.print("Enter urgency level (LOW/MEDIUM/HIGH): ");
                        String urgency = input.nextLine();

                        System.out.print("Enter location: ");
                        String location = input.nextLine();

                        if (isValidPriority(urgency) == false || location.equals("")) {

                            System.out.println("Invalid technical support information.");
                        } else {

                            TechnicalSupportRequest request =
                                    new TechnicalSupportRequest(id, name, description,
                                            date, priority, urgency, location);

                            manager.addRequest(request);
                        }
                    }
                } else {
                    System.out.println("Invalid request type.");
                }
            }

            else if (choice == 2) {
                manager.displayAllRequests();
            }

            else if (choice == 3) {

                System.out.print("Enter request ID: ");
                int id = input.nextInt();
                input.nextLine();

                manager.displayRequestDetails(id);
            }

            else if (choice == 4) {

                System.out.println("Search by:");
                System.out.println("1. Requester name");
                System.out.println("2. Request type");
                System.out.println("3. Priority");
                System.out.println("4. Status");

                System.out.print("Enter your choice: ");
                int searchChoice = input.nextInt();
                input.nextLine();

                System.out.print("Enter search value: ");
                String value = input.nextLine();

                if (searchChoice == 1) {
                    manager.searchByRequesterName(value);
                } else if (searchChoice == 2) {
                    manager.searchByType(value);
                } else if (searchChoice == 3) {
                    manager.searchByPriority(value);
                } else if (searchChoice == 4) {
                    manager.searchByStatus(value);
                } else {
                    System.out.println("Invalid search choice.");
                }
            }

            else if (choice == 5) {

                System.out.println("Available statuses:");
                System.out.println("UNDER_REVIEW");
                System.out.println("APPROVED");
                System.out.println("REJECTED");
                System.out.println("COMPLETED");

                System.out.print("Enter request ID: ");
                int id = input.nextInt();
                input.nextLine();

                System.out.print("Enter new status: ");
                String status = input.nextLine();

                manager.updateRequestStatus(id, status);
            }

            else if (choice == 6) {

                System.out.print("Enter request ID: ");
                int id = input.nextInt();
                input.nextLine();

                manager.cancelRequest(id);
            }

            else if (choice == 7) {
                manager.displayRequestSummary();
            }

            else if (choice == 8) {
                System.out.println("Exiting the system... Thank you! :D");
            }

            else {
                System.out.println("Invalid choice! Please try again.");
            }
        }

        input.close();
    }

    public static boolean isValidPriority(String value) {

        return value.equals("LOW")
                || value.equals("MEDIUM")
                || value.equals("HIGH");
    }

    public static boolean isValidTime(int time) {

        int hours = time / 100;
        int minutes = time % 100;

        return hours >= 0 && hours <= 23
                && minutes >= 0 && minutes <= 59;
    }
}
