import java.util.ArrayList;

public class BooKing {

    private int BookingId;
    private Movie movie;
    private Seat seat;

    public BooKing(int bookingId, Movie movie, Seat seat) {
        BookingId = bookingId;
        this.movie = movie;
        this.seat = seat;
    }

    public int getBookingId() {
        return BookingId;
    }

    public void setBookingId(int bookingId) {
        BookingId = bookingId;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public Seat getSeat() {
        return seat;
    }

    public void setSeat(Seat seat) {
        this.seat = seat;
    }
    public String toString(){
        return "\nBooking Id :" + BookingId + "\nMovie" + movie.toString() + "\nSeat :" + seat.toString() +"\n___________X__________";
    }
}

