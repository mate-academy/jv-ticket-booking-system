package mate.academy;

import java.util.concurrent.Semaphore;

public class TicketBookingSystem {
    private final Semaphore semaphore;

    public TicketBookingSystem(int totalSeats) {
        this.semaphore = new Semaphore(totalSeats);
    }

    public BookingResult attemptBooking(String user) {
        BookingResult bookingResult = new BookingResult(user, false, "No seats available.");;
        if (semaphore.tryAcquire()) {
            bookingResult = new BookingResult(user, true, "Booking successful.");
        }
        return bookingResult;
    }
}
