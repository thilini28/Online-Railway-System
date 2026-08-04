import java.util.Scanner;

interface SeatService {
    boolean checkAvailability(int seatsRequired);
    void bookSeats(int seats);
    void displaySeatStatus();
}

abstract class TrainBase {
    private String trainName;
    private int totalSeats;
    private int bookedSeats;

    TrainBase(String trainName, int totalSeats) {
        this.trainName = trainName;
        this.totalSeats = totalSeats;
        this.bookedSeats = 0;
    }

    public String getTrainName() {
        return trainName;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public int getBookedSeats() {
        return bookedSeats;
    }

    public void setBookedSeats(int seats) {
        this.bookedSeats = seats;
    }

    public abstract void displayTrainInfo();
}

class Train extends TrainBase implements SeatService {
    Train(String trainName, int totalSeats) {
        super(trainName, totalSeats);
    }

    public boolean checkAvailability(int seatsRequired) {
        int available = getTotalSeats() - getBookedSeats();
        return available >= seatsRequired;
    }

    public void bookSeats(int seats) {
        int available = getTotalSeats() - getBookedSeats();
        if (available >= seats) {
            setBookedSeats(getBookedSeats() + seats);
            System.out.println(seats + " seats booked successfully on " + getTrainName() + ".");
        } else {
            System.out.println("Only " + available + " seats available. Booking failed.");
        }
    }

    public void displaySeatStatus() {
        System.out.println("Train: " + getTrainName());
        System.out.println("Total Seats: " + getTotalSeats());
        System.out.println("Booked Seats: " + getBookedSeats());
        System.out.println("Available Seats: " + (getTotalSeats() - getBookedSeats()));
    }

    public void displayTrainInfo() {
        System.out.println("Train Name: " + getTrainName() + " | Capacity: " + getTotalSeats());
    }
}

public class SeatAvailabilityCheck {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Train train1 = new Train("Express 101", 100);

        while (true) {
            System.out.println("\n===== Real-Time Railway Menu =====");
            System.out.println("1. Check Seat Availability");
            System.out.println("2. Book Seats");
            System.out.println("3. Display Seat Status");
            System.out.println("4. Display Train Info");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = scan.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter number of seats to check: ");
                    int seats = scan.nextInt();
                    if (train1.checkAvailability(seats)) {
                        System.out.println("Seats are available.");
                    } else {
                        System.out.println("Seats are NOT available.");
                    }
                    break;

                case 2:
                    System.out.print("Enter number of seats to book: ");
                    int seatsToBook = scan.nextInt();
                    train1.bookSeats(seatsToBook);
                    break;

                case 3:
                    train1.displaySeatStatus();
                    break;

                case 4:
                    train1.displayTrainInfo();
                    break;

                case 5:
                    System.out.println("Exiting system.");
                    scan.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
