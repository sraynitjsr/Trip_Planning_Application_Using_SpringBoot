import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class MyService {

    private TripRepository tripRepository;

    public MyService(TripRepository tripRepository) {
        this.tripRepository = tripRepository;
    }

    public List<Trip> getAllTrips() {
        return tripRepository.findAll();
    }

    public Trip getTripById(int tripId) {
        return tripRepository.findById(tripId);
    }

    public Trip createTrip(
            String source,
            String destination,
            LocalDate startDate,
            LocalDate endDate,
            double budget,
            String travelMode) {

        if (source == null || source.isBlank()
                || destination == null || destination.isBlank()) {
            throw new IllegalArgumentException("Source and destination are required");
        }

        if (startDate == null || endDate == null
                || endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("Invalid trip dates");
        }

        if (budget <= 0) {
            throw new IllegalArgumentException("Budget must be positive");
        }

        int id = tripRepository.generateId();

        Trip trip = new Trip(
                id,
                source,
                destination,
                startDate,
                endDate,
                budget,
                travelMode
        );

        tripRepository.save(trip);

        return trip;
    }

    public List<Trip> searchDestination(String destination) {

        return tripRepository.findAll()
                .stream()
                .filter(trip -> trip.getDestination()
                        .equalsIgnoreCase(destination))
                .collect(Collectors.toList());
    }

    public List<Trip> filterByBudget(double maxBudget) {

        return tripRepository.findAll()
                .stream()
                .filter(trip -> trip.getBudget() <= maxBudget)
                .collect(Collectors.toList());
    }

    public boolean cancelTrip(int tripId) {

        Trip trip = tripRepository.findById(tripId);

        if (trip == null) {
            return false;
        }

        trip.setStatus("CANCELLED");

        return true;
    }

    public boolean deleteTrip(int tripId) {
        return tripRepository.delete(tripId);
    }
}
