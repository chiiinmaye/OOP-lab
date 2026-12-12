import java.util.Scanner;

// Custom Exception
class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String msg) {
        super(msg);
    }
}

// Reservation class
class Reservation {
    boolean seats[] = new boolean[6];  // Seats 1 to 5

    void reserveSeat(int seatNo) throws SeatAlreadyBookedException {

        // Check invalid seat number
        if (seatNo < 1 || seatNo > 5) {
            throw new IllegalArgumentException("Invalid seat number!");
        }

        // Check if seat is already booked
        if (seats[seatNo]) {
            throw new SeatAlreadyBookedException("Seat already booked!");
        }

        seats[seatNo] = true;
        System.out.println("Seat " + seatNo + " reserved successfully!");
    }
}

// Main class
public class RailwayReservation {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        try {
            System.out.print("Enter seat number (1-5): ");
            int seat = sc.nextInt();

            r.reserveSeat(seat);
        }

        catch (SeatAlreadyBookedException e) {
            System.out.println(e.getMessage());
        }

        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        catch (java.util.InputMismatchException e) {
            System.out.println("Incorrect input! Enter a valid integer.");
        }

        finally {
            System.out.println("Transaction completed.");
            sc.close();
        }
        System.out.println("Chinmaye R 1WN25CS055");
    }
}
