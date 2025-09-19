package model.implementations;

import model.connection.DBconnection;
import model.exceptions.UpdateException;

import java.util.Scanner;
import java.sql.Connection;
import java.sql.SQLException;

public class Update {

    public static void updateContact(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Type the id of the contact you want to update: ");
        Integer id = sc.nextInt();
        sc.nextLine();
        System.out.println("What do you want to update?\n1-Telephone\n2-Address\n3-Back to menu");
        System.out.print("Option: ");
        var option= sc.nextInt();
        sc.nextLine();

        switch(option) {
            case 1:
                System.out.print("Type the new number: ");
                String number = sc.nextLine();
                try(Connection con = DBconnection.makeConnection()){
                    String query = "update contacts set number = ? where id = ?";
                    var ps = con.prepareStatement(query);
                    ps.setString(1,number);
                    ps.setInt(2,id);
                    ps.execute();
                }catch(SQLException e){
                    e.printStackTrace();
                    throw new UpdateException("Couldn't update the contact information");
                }
                break;

            case 2:
                System.out.print("Type the new address: ");
                String address = sc.nextLine();
                try(Connection con = DBconnection.makeConnection()){
                    String query = "update contacts set address = ? where id = ?";
                    var ps = con.prepareStatement(query);
                    ps.setString(1,address);
                    ps.setInt(2,id);
                    ps.execute();
                }catch(SQLException e){
                    e.printStackTrace();
                    throw new UpdateException("Couldn't update the contact information");
                }
                break;

            case 3:
                break;

            default:
                System.out.println("Please insert a valid option");
        }
    }
}
