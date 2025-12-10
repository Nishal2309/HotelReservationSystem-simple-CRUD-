import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;
import java.sql.Connection;
import  java.sql.Statement;
import java.sql.ResultSet;

public class HotelReservation {
      private static final String url="jdbc:mysql://127.0.0.1:3306/hotel_db";

      private static final String username="root";

      private static final  String password="Nishal2309@";

   public  static void main(String[]args) throws ClassNotFoundException, SQLException{
       try {
        Class.forName("com.mysql.cj.jdbc.Driver");
           //System.out.println("Driver load successfully.......");
    }catch(ClassNotFoundException e){
        System.out.println(e.getMessage());
    }

       try{
           Connection connection=DriverManager.getConnection(url,username,password);
           while(true){
               System.out.println();
               System.out.println("Hotel Management System");
               Scanner scanner= new Scanner(System.in);
               System.out.println("1.Reserve a room");
               System.out.println("2.View Reservation");
               System.out.println("3.Get room number");
               System.out.println("4.Update reservation");
               System.out.println("5.Delete reservation");
               System.out.println("0.Exit");
               System.out.println("Choose an option");
               int choice=scanner.nextInt();
               switch(choice){
                   case 1: reserveRoom(connection,scanner);
                            break;
                   case 2: viewReservation(connection);
                            break;
                   case 3: getRoomNumber(connection,scanner);
                             break;
                   case 4: updateReservation(connection,scanner);
                              break;
                   case 5: deleteReservation(connection,scanner);
                            break;
                   case 0:  exit();
                           scanner.close();
                           return;
                   default:
                       System.out.println("Invalid input, Try again");

               }
           }

       }catch (SQLException e){
           System.out.println(e.getMessage());
       }catch(InterruptedException e){
           throw new RuntimeException(e);
       }


   }

    private static void reserveRoom(Connection connection,Scanner scanner){
       try{
           System.out.println("Enter guest name: ");
           String guestName= scanner.next();
           scanner.nextLine();

           System.out.println("Enter room number");
           int roomNumber=scanner.nextInt();

           System.out.println("Enter contact number");
           String contactNumber=scanner.next();
           String sql = "INSERT INTO reservations (guest_name, room_number, contact_number) "
                   + "VALUES ('" + guestName + "', " + roomNumber + ", '" + contactNumber + "')";

           try(Statement statement=connection.createStatement()){
               int affectRows=statement.executeUpdate(sql);
               if(affectRows>0){
                   System.out.println("Reservation successful");
               }else{
                   System.out.println("Reservation failed");
               }
           }

       }catch(SQLException e){
           e.printStackTrace();
       }
   }

   private static  void viewReservation(Connection connection) throws SQLException {
       String sql="Select from reservation_id ,guest_name,room_number,contact_number,reservation_date from reservations";

       try(Statement statement=connection.createStatement();
           ResultSet resultSet=statement.executeQuery(sql)){

           while(resultSet.next()){

               int reservationId= resultSet.getInt("reservation_id");
               String guestName=resultSet.getString("guest_name");
               int roomNumber=resultSet.getInt("room_number");
               String contactNumber=resultSet.getString("contact_number");
               String reservationDate=resultSet.getTimestamp("reservation_date").toString();



           }
       }
   }



  private static  void getRoomNumber(Connection connection,Scanner scanner){
       try{
           System.out.println("Enter reservation  ID :");
           int reservationId=scanner.nextInt();
           System.out.println("Enter guest Name");
           String guestName=scanner.next();

           String sql="Select room_number from reservations "+ "where reservation_id= "+
                   reservationId +" and guest_name ="+guestName+" '";

           try (Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(sql)){

               if(resultSet.next()){
                  int roomNumber= resultSet.getInt( "room_number");
                   System.out.println("Room number for Reservation ID"+ reservationId+"And guest "+guestName+"is :"+ roomNumber);

               }else{
                   System.out.println("Reservation is not found for given id and guest name");
               }


           }
       }catch(SQLException e){
           e.printStackTrace();
       }
   }

    private static void updateReservation(Connection connection,Scanner scanner){

       try{
           System.out.println("Enter reservation ID to update");
           int reservationId=scanner.nextInt();
           scanner.nextLine();

           if(!reservationExists(connection,reservationId)){
               System.out.println("Reservation is not found for given Id");
               return;
           }

           System.out.println("Enter new guest name");
           String newGuestName=scanner.nextLine();
           System.out.println("Enter new room number");
           int newRoomNumber=scanner.nextInt();
           System.out.println("Enter new contact number");
           String newContactNumber=scanner.next();


           String sql="UPDATE reservations SET guest_name= "+ newGuestName+"' ,"+
                   "room_number"+ newRoomNumber+
                   "contact_number"+ newContactNumber +
                   "where reservation_id="+ reservationId;

           try(Statement statement=connection.createStatement()){
               int  affectRows= statement.executeUpdate(sql);

               if(affectRows>0){
                   System.out.println("Updation successfull");
               }else{
                   System.out.println("updation fail");
               }
           }

       }catch(SQLException e){
           e.printStackTrace();

       }

   }

   private static void deleteReservation(Connection connection, Scanner scanner){
       try{
           System.out.println("Enter reservation ID to delete");
           int  reservationId= scanner.nextInt();


           if(!reservationExists(connection,reservationId)){
               System.out.println("Reservation is not found for the given ID");
               return;
           }

           String sql="Delete from reservations where reservation_id="+ reservationId;

           try(Statement statement=connection.createStatement()){
               int affectedRow= statement.executeUpdate(sql);

               if(affectedRow>0){
                   System.out.println("Reservation delete succefully");
               }else{
                   System.out.println("Deletion failed");
               }
           }

       }catch(SQLException e){
           e.printStackTrace();

       }


   }



    private static  boolean reservationExists(Connection connection,int reservationId){
       try {
           String sql=" select reservation_id from reservation where reservation_id="+reservationId;

           try(Statement statement=connection.createStatement();
               ResultSet resultSet=statement.executeQuery(sql)){

               return resultSet.next();
           }

       }catch(SQLException e){
           e.printStackTrace();
           return false;
       }
    }


   public static  void exit() throws  InterruptedException{

       System.out.println("Existing system");
       int i=5;
       while(i!=0){
           System.out.println(".");
           Thread.sleep(450);
           i--;
       }
       System.out.println();
       System.out.println("THANK FOR USING HOTEL MANAGEMENT SYSTEM");


    }















    }

