package model.implementations;

import model.connection.DBconnection;
import model.exceptions.ContactNotFound;

import java.sql.*;
import java.util.Scanner;

public class PrintList {


    public static void listAllContacts(){

        try(Connection con = DBconnection.makeConnection()){
            String query = "Select * from contacts";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while(rs.next()){
                try{
                    System.out.println("\n" + "ID: " + rs.getInt("id")
                            + "\n" + "Name: " + rs.getString("name")
                            + "\n" + "Number: " + rs.getString("number")
                            + "\n" + "Address: " + rs.getString("address"));
                }catch(SQLException e){
                    System.out.println(e.getMessage());
                    e.printStackTrace();
                }
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }


    public static void searchContact(Integer id) throws ContactNotFound{
        try(Connection con = DBconnection.makeConnection()){
            String query = "Select * from contacts where id = ?";
            var ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            rs.next();
            System.out.println("\n" + "ID: " + rs.getInt("id")
                                + "\n" +"Name: " + rs.getString("name")
                                + "\n" + "Number: " + rs.getString("number")
                                + "\n"  + "Address: " + rs.getString("address"));

        }catch(SQLException e){
            e.printStackTrace();
            throw new ContactNotFound("Contact not found in the list");
        }
    }

}
