import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

public class BookingService {

    HashMap<Integer, Movie> movies = new HashMap<>();
    HashMap<Integer, ArrayList<Seat>> seats = new HashMap<>();
    ArrayList<BooKing> booking = new ArrayList<>();

    void CancelBooking( Date date ,int movId ,ArrayList<Integer>seatNu){
        Movie movie = movies.get(movId);
        if(movie == null){
            System.out.println("Movie not found");
            return;
        }
        if(!movie.getDate().equals(date)){
            System.out.println("Movie date not match");
            return;
        }
       for(Seat seat:seats.get(movId)){
           seat.setBooked(false);
       }
        System.out.println("Booking Cancelled Successfully");
    }
    void BookingDetails() {
        System.out.println(booking.toString());
    }

    void BookingMovie(Date date, Integer movieId, ArrayList<Integer> seatNO) {
        double amount = 0;
        Movie movie = movies.get(movieId);
        if (movie == null) {
            System.out.println("Movie Not Found");
            return;
        }
        if (!movie.getDate().equals(date)) {
            System.out.println("Movie Not Available On This Date");
            return;
        }
        ArrayList<Seat> se = seats.get(movieId);
        for (Integer seatNo : seatNO) {
            Seat seat = se.get(seatNo - 1);
            if (seat.isBooked()) {
                System.out.println("Seat " + seatNo + " Already Booked");
                return;
            }
        }
        for (Integer seatNo : seatNO) {
            Seat seat = se.get(seatNo - 1);
            seat.setBooked(true);
            booking.add(new BooKing(booking.size() + 1, movie, seat));
            amount += movie.getMoviePrice();
        }
        System.out.println("\nBooking Successful");
        System.out.println("Seats Booked : " + seatNO);
        System.out.println("Total Amount : ₹" + amount);
    }

    void viewSeats(Date date, int movieId) {
        Movie movie = movies.get(movieId);
        if (movie == null) {
            System.out.println("Movie Not Found");
            return;
        }
        if (!movie.getDate().equals(date)) {
            System.out.println("Movie Not Available On This Date");
            return;
        }
        ArrayList<Seat> se = seats.get(movieId);
        System.out.println("\nMovie : " + movie.getMovieName());
        for (Seat seat : se) {
            System.out.println("Seat No : " + seat.getSeatNumber() + " -> " + (seat.isBooked() ? "Booked" : "Available"));
        }
    }

    void RegisterMovies(Movie movie) {
        movies.put(movie.getMovieId(), movie);
        ArrayList<Seat> se = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            se.add(new Seat(i));
        }
        seats.put(movie.getMovieId(), se);
        System.out.println("Movie " + movie.getMovieName() + " Registered Successfully");
    }

    void viewAllMovies() {
        for (Integer m : movies.keySet()) {
            Movie movi = movies.get(m);
            System.out.println(movi.toString());
        }
    }

}
