import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class MyController {

    private MyService myService;
    private Scanner scanner;

    public MyController(MyService myService) {
        this.myService = myService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {

        while (true) {

            System.out.println("\n========== TRIP PLANNER ==========");
            System.out.println("1. View All Trips");
            System.out.println("2. View Trip By ID");
            System.out.println("3. Create New Trip");
            System.out.println("4. Search Destination");
            System.out.println("5. Filter Trips By Budget");
            System.out.println("6. Cancel Trip");
            System.out.println("7. Delete Trip");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:
                    viewAllTrips();
                    break;

                case 2:
                    viewTripById();
                    break;

                case 3:
                    createTrip();
                    break;

                case 4:
                    searchDestination();
                    break;

                case 5:
                    filterByBudget();
                    break;

                case 6:
                    cancelTrip();
                    break;

                case 7:
                    deleteTrip();
                    break;

                case 8:
                    System.out.println("Thank You For Using Trip Planner!");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    private void viewAllTrips() {

        List<Trip> trips = myService.getAllTrips();

        if (trips.isEmpty()) {
            System.out.println("No Trips Found");
            return;
        }

        trips.forEach(System.out::println);
    }

    private void viewTripById() {

        System.out.print("Enter Trip ID: ");

        int id = Integer.parseInt(scanner.nextLine());

        Trip trip = myService.getTripById(id);

        if (trip == null) {
            System.out.println("Trip Not Found");
        } else {
            System.out.println(trip);
        }
    }

    private void createTrip() {

        try {
            System.out.print("Enter Source: ");
            String source = scanner.nextLine();

            System.out.print("Enter Destination: ");
            String destination = scanner.nextLine();

            System.out.print("Enter Start Date (YYYY-MM-DD): ");
            LocalDate startDate = LocalDate.parse(scanner.nextLine());

            System.out.print("Enter End Date (YYYY-MM-DD): ");
            LocalDate endDate = LocalDate.parse(scanner.nextLine());

            System.out.print("Enter Budget: ");
            double budget = Double.parseDouble(scanner.nextLine());

            System.out.print("Enter Travel Mode: ");
            String travelMode = scanner.nextLine();

            Trip trip = myService.createTrip(
                    source,
                    destination,
                    startDate,
                    endDate,
                    budget,
                    travelMode
            );

            System.out.println("Trip Created Successfully!");
            System.out.println(trip);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void searchDestination() {

        System.out.print("Enter Destination: ");

        String destination = scanner.nextLine();

        List<Trip> trips = myService.searchDestination(destination);

        if (trips.isEmpty()) {
            System.out.println("No Matching Trips Found");
        } else {
            trips.forEach(System.out::println);
        }
    }

    private void filterByBudget() {

        System.out.print("Enter Maximum Budget: ");

        double budget = Double.parseDouble(scanner.nextLine());

        List<Trip> trips = myService.filterByBudget(budget);

        if (trips.isEmpty()) {
            System.out.println("No Trips Found Within This Budget");
        } else {
            trips.forEach(System.out::println);
        }
    }

    private void cancelTrip() {

        System.out.print("Enter Trip ID: ");

        int id = Integer.parseInt(scanner.nextLine());

        if (myService.cancelTrip(id)) {
            System.out.println("Trip Cancelled Successfully!");
        } else {
            System.out.println("Trip Not Found!");
        }
    }

    private void deleteTrip() {

        System.out.print("Enter Trip ID: ");

        int id = Integer.parseInt(scanner.nextLine());

        if (myService.deleteTrip(id)) {
            System.out.println("Trip Deleted Successfully!");
        } else {
            System.out.println("Trip Not Found!");
        }
    }
}
