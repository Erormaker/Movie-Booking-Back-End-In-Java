import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
           BookingService bs = new BookingService();
        ArrayList<Integer> SeatNo  = new ArrayList<>();
        boolean Start = true;
           while (Start) {
               System.out.println("________________________________");
               System.out.println("Enter 1 to register a new movie");
               System.out.println("Enter 2 to View Movie seat");
               System.out.println("Enter 3 to view seat number");
               System.out.println("Enter 4 to Book a movie");
               System.out.println("Enter 5 to view Booking Details");
               System.out.println("Enter 6 to Cancel Booking");
               System.out.println("Enter 7 to Exit");
               System.out.println("________________________________");
               int choois;
               choois = sc.nextInt();
               switch(choois){
                   case 1:
                       Movie m = new Movie();
                       bs.RegisterMovies(m);
                       break;
                   case 2:
                       bs.viewAllMovies();
                       break;
                   case 3:
                       sc.nextLine();
                       System.out.println("Enter Date (dd-MM-yyyy)");
                       String dateString = sc.nextLine();
                       System.out.println("Enter Movie Id");
                       int id = sc.nextInt();
                       try {
                           SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
                           Date date = sdf.parse(dateString);
                           bs.viewSeats(date, id);
                       } catch (ParseException e) {
                           System.out.println("Invalid Date Format");
                       }
                       break;
                   case 4:
                       ArrayList<Integer> seatNo = new ArrayList<>();
                       sc.nextLine();
                       System.out.println("Enter Date (dd-MM-yyyy)");
                       String date = sc.nextLine();
                       System.out.println("Enter Movie Id");
                       int Id = sc.nextInt();
                       System.out.println("Enter How many Seats you Need :");
                       int count = sc.nextInt();
                       System.out.println("Enter Seat Number");
                       for(int i = 1 ; i <= count ; i++ ){
                           System.out.println("Your Seat Number" + i);
                           seatNo.add(sc.nextInt());
                       }
                       try {
                           SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
                           Date d = sdf.parse(date);
                           bs.BookingMovie(d,Id,seatNo);
                       } catch (ParseException e) {
                           System.out.println("Invalid Date Format");
                       }
                       break;
                   case 5:
                       bs.BookingDetails();
                       break;
                   case 6:
                       ArrayList<Integer> seatNo1 = new ArrayList<>();
                       sc.nextLine();
                       System.out.println("Enter Date (dd-MM-yyyy)");
                       String date1 = sc.nextLine();
                       System.out.println("Enter Movie Id");
                       int Id1 = sc.nextInt();
                       System.out.println("Enter How many Seats you Need cancel :");
                       int count1 = sc.nextInt();
                       System.out.println("Enter Seat Number");
                       for(int i = 1 ; i <= count1 ; i++ ){
                           System.out.println("Your CancelSeat Number" + i);
                           seatNo1.add(sc.nextInt());
                       }
                       try {
                           SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
                           Date d1 = sdf.parse(date1);
                           bs.CancelBooking(d1,Id1,seatNo1);
                       } catch (ParseException e) {
                           System.out.println("Invalid Date Format");
                       }
                       break;
                   case 7:
                       Start=true;
                       System.out.println("Thank you for using our service");
                       break;
               }
           }

    }
}