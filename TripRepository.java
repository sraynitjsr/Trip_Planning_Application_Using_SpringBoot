import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TripRepository {

    private List<Trip> trips = new ArrayList<>();

    public TripRepository() {

        trips.add(new Trip(
                1,
                "Bangalore",
                "Goa",
                LocalDate.of(2027, 1, 10),
                LocalDate.of(2027, 1, 15),
                15000,
                "TRAIN"
        ));

        trips.add(new Trip(
                2,
                "Bangalore",
                "Manali",
                LocalDate.of(2027, 2, 5),
                LocalDate.of(2027, 2, 12),
                30000,
                "FLIGHT"
        ));

        trips.add(new Trip(
                3,
                "Chennai",
                "Mysore",
                LocalDate.of(2027, 3, 1),
                LocalDate.of(2027, 3, 4),
                8000,
                "BUS"
        ));
    }

    public List<Trip> findAll() {
        return trips;
    }

    public Trip findById(int tripId) {

        for (Trip trip : trips) {
            if (trip.getTripId() == tripId) {
                return trip;
            }
        }

        return null;
    }

    public void save(Trip trip) {
        trips.add(trip);
    }

    public boolean delete(int tripId) {
        return trips.removeIf(
                trip -> trip.getTripId() == tripId
        );
    }

    public int generateId() {
        return trips.stream()
                .mapToInt(Trip::getTripId)
                .max()
                .orElse(0) + 1;
    }
}
