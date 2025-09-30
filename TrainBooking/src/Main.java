class TrainBooking {
    private int availableSeats = 2;

    public synchronized boolean bookSeat(String userName) {
        if (availableSeats > 0) {
            System.out.println(userName + " is checking seat availability...");
            System.out.println("Seats available: " + availableSeats);

            try {
                Thread.sleep(1000); // Simulate booking process
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            availableSeats--;
            System.out.println(userName + " successfully booked! Seats left: " + availableSeats);
            return true;
        } else {
            System.out.println(userName + " - Sorry! No seats available.");
            return false;
        }
    }
}

class User extends Thread {
    private TrainBooking booking;
    private String userName;

    public User(String userName, TrainBooking booking) {
        this.userName = userName;
        this.booking = booking;
    }

    @Override
    public void run() {
        booking.bookSeat(userName);
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        TrainBooking booking = new TrainBooking();

        User u1 = new User("User-1", booking);
        User u2 = new User("User-2", booking);
        User u3 = new User("User-3", booking);
        User u4 = new User("User-4", booking);
        User u5 = new User("User-5", booking);

        u1.start();
        u2.start();
        u3.start();
        u4.start();
        u5.start();

        u1.join();
        u2.join();
        u3.join();
        u4.join();
        u5.join();

        System.out.println("\nBooking process completed!");
    }
}