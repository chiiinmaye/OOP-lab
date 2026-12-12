class BusReservation {

    boolean seatBooked = false;

    // Without synchronization
    void bookSeatWithoutSync(String name) {

        if (!seatBooked) {
            System.out.println(name + " is booking the seat...");

            try {
                Thread.sleep(100);
            }
            catch (InterruptedException e) {
                System.out.println(e);
            }

            seatBooked = true;
            System.out.println(name + " booked the seat successfully!");
        }
        else {
            System.out.println(name + ": Seat already booked!");
        }
    }

    // With synchronization
    synchronized void bookSeatWithSync(String name) {

        if (!seatBooked) {
            System.out.println(name + " is booking the seat...");

            try {
                Thread.sleep(100);
            }
            catch (InterruptedException e) {
                System.out.println(e);
            }

            seatBooked = true;
            System.out.println(name + " booked the seat successfully!");
        }
        else {
            System.out.println(name + ": Seat already booked!");
        }
    }
}

public class BusReservationDemo {

    public static void main(String args[]) throws InterruptedException {

        // Without synchronization
        System.out.println("WITHOUT SYNCHRONIZATION");

        BusReservation bus1 = new BusReservation();

        Thread t1 = new Thread(() ->
            bus1.bookSeatWithoutSync("Customer 1"));

        Thread t2 = new Thread(() ->
            bus1.bookSeatWithoutSync("Customer 2"));

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        // With synchronization
        System.out.println("\nWITH SYNCHRONIZATION");

        BusReservation bus2 = new BusReservation();

        Thread t3 = new Thread(() ->
            bus2.bookSeatWithSync("Customer 1"));

        Thread t4 = new Thread(() ->
            bus2.bookSeatWithSync("Customer 2"));

        t3.start();
        t4.start();

        t3.join();
        t4.join();
        System.out.println("Chinmaye R 1WN25CS055");
    }
}
