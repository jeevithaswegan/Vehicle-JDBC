package jbdcdemo;

import java.sql.*;
import java.util.Scanner;

public class VehicleJDBC {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/jdbc";
        String username = "root";
        String password = "Root@123";

        try {

            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Connection Successful");

            int choice;

            do {

                System.out.println("\n===== VEHICLE MANAGEMENT =====");
                System.out.println("1. Insert Vehicle");
                System.out.println("2. Get All Vehicles");
                System.out.println("3. Get Vehicle By ID");
                System.out.println("4. Get Vehicle By Make");
                System.out.println("5. Update Vehicle");
                System.out.println("6. Delete Vehicle");
                System.out.println("7. Exit");

                System.out.print("Enter Your Choice : ");
                choice = sc.nextInt();

                switch(choice) {

                // CASE 1 : INSERT VEHICLE
                case 1:

                    System.out.print("Enter Vehicle ID : ");
                    int id = sc.nextInt();

                    System.out.print("Enter Vehicle Make : ");
                    String make = sc.next();

                    System.out.print("Enter Vehicle Model : ");
                    String model = sc.next();

                    System.out.print("Enter Vehicle Year : ");
                    int year = sc.nextInt();

                    String sql = "INSERT INTO vehicle(id,make,model,year) VALUES(?,?,?,?)";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1,id);
                    ps.setString(2,make);
                    ps.setString(3,model);
                    ps.setInt(4,year);

                    int result = ps.executeUpdate();

                    if(result > 0)
                        System.out.println("Vehicle Inserted Successfully");
                    else
                        System.out.println("Insertion Failed");

                    ps.close();

                    break;

                // CASE 2 : GET ALL VEHICLES
                case 2:

                    Statement stmt = con.createStatement();

                    ResultSet rs = stmt.executeQuery("SELECT * FROM vehicle");

                    System.out.println("-----------------------------------------");
                    System.out.println("ID\tMAKE\tMODEL\tYEAR");
                    System.out.println("-----------------------------------------");

                    while(rs.next()) {

                        System.out.println(
                                rs.getInt("id") + "\t" +
                                rs.getString("make") + "\t" +
                                rs.getString("model") + "\t" +
                                rs.getInt("year"));

                    }

                    rs.close();
                    stmt.close();

                    break;

                // CASE 3 : GET VEHICLE BY ID
                case 3:

                    System.out.print("Enter Vehicle ID : ");
                    int vehicleId = sc.nextInt();

                    PreparedStatement ps1 = con.prepareStatement(
                            "SELECT * FROM vehicle WHERE id=?");

                    ps1.setInt(1, vehicleId);

                    ResultSet rs1 = ps1.executeQuery();

                    if(rs1.next()) {

                        System.out.println("ID : " + rs1.getInt("id"));
                        System.out.println("Make : " + rs1.getString("make"));
                        System.out.println("Model : " + rs1.getString("model"));
                        System.out.println("Year : " + rs1.getInt("year"));

                    } else {

                        System.out.println("Vehicle Not Found");

                    }

                    rs1.close();
                    ps1.close();

                    break;

                // CASE 4 : GET VEHICLE BY MAKE
                case 4:

                    System.out.print("Enter Vehicle Make : ");
                    String vehicleMake = sc.next();

                    PreparedStatement ps2 = con.prepareStatement(
                            "SELECT * FROM vehicle WHERE make=?");

                    ps2.setString(1, vehicleMake);

                    ResultSet rs2 = ps2.executeQuery();

                    while(rs2.next()) {

                        System.out.println(
                                rs2.getInt("id") + " " +
                                rs2.getString("make") + " " +
                                rs2.getString("model") + " " +
                                rs2.getInt("year"));

                    }

                    rs2.close();
                    ps2.close();

                    break;

                // CASE 5 : UPDATE VEHICLE
                case 5:

                    System.out.print("Enter Vehicle ID to Update : ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Make : ");
                    String newMake = sc.next();

                    System.out.print("Enter New Model : ");
                    String newModel = sc.next();

                    System.out.print("Enter New Year : ");
                    int newYear = sc.nextInt();

                    PreparedStatement ps3 = con.prepareStatement(
                            "UPDATE vehicle SET make=?, model=?, year=? WHERE id=?");

                    ps3.setString(1, newMake);
                    ps3.setString(2, newModel);
                    ps3.setInt(3, newYear);
                    ps3.setInt(4, updateId);

                    int update = ps3.executeUpdate();

                    if(update > 0)
                        System.out.println("Vehicle Updated Successfully");
                    else
                        System.out.println("Vehicle Not Found");

                    ps3.close();

                    break;

                // CASE 6 : DELETE VEHICLE
                case 6:

                    System.out.print("Enter Vehicle ID to Delete : ");
                    int deleteId = sc.nextInt();

                    PreparedStatement ps4 = con.prepareStatement(
                            "DELETE FROM vehicle WHERE id=?");

                    ps4.setInt(1, deleteId);

                    int delete = ps4.executeUpdate();

                    if(delete > 0)
                        System.out.println("Vehicle Deleted Successfully");
                    else
                        System.out.println("Vehicle Not Found");

                    ps4.close();

                    break;

                // CASE 7 : EXIT
                case 7:

                    System.out.println("Thank You...");
                    break;

                default:

                    System.out.println("Invalid Choice");
                }

            } while(choice != 7);

            con.close();
            sc.close();

        } catch(SQLException e) {

            e.printStackTrace();

        }

    }

}