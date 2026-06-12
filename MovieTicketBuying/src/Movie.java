import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Movie {

    private int MovieId;
    private String MovieName;
    private String MovieLanguage;
    private Double MoviePrice;
    private Date date;

    Scanner sc = new Scanner(System.in);

    public Movie() {

        System.out.println("Enter Your Movie Details");

        System.out.println("Enter Your Movie Id");
        MovieId = sc.nextInt();

        System.out.println("Enter Your Movie Name");
        MovieName = sc.next();

        System.out.println("Enter Your Movie Language");
        MovieLanguage = sc.next();

        System.out.println("Enter Your Movie Price");
        MoviePrice = sc.nextDouble();

        System.out.println("Enter Movie Date (dd-MM-yyyy)");
        String dateInput = sc.next();

        SimpleDateFormat sdf =
                new SimpleDateFormat("dd-MM-yyyy");

        try {

            date = sdf.parse(dateInput);

        } catch (ParseException e) {

            System.out.println("Invalid Date Format");
        }
    }

    public int getMovieId() {
        return MovieId;
    }

    public void setMovieId(int movieId) {
        MovieId = movieId;
    }

    public String getMovieName() {
        return MovieName;
    }

    public void setMovieName(String movieName) {
        MovieName = movieName;
    }

    public Double getMoviePrice() {
        return MoviePrice;
    }

    public void setMoviePrice(Double moviePrice) {
        MoviePrice = moviePrice;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getMovieLanguage() {
        return MovieLanguage;
    }

    public void setMovieLanguage(String movieLanguage) {
        MovieLanguage = movieLanguage;
    }


    @Override
    public String toString() {

        SimpleDateFormat sdf =
                new SimpleDateFormat("dd-MM-yyyy");

        return "MovieId : " + MovieId
                + "\nMovieName : " + MovieName
                + "\nMovieLanguage : " + MovieLanguage
                + "\nMoviePrice : " + MoviePrice
                + "\nDate : " + sdf.format(date);
    }
}