public class MyMain {

    public static void main(String[] args) {

        TripRepository tripRepository = new TripRepository();

        MyService myService = new MyService(tripRepository);

        MyController myController = new MyController(myService);

        myController.start();
    }
}
