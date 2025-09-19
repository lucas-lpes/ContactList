package model.implementations;

import model.connection.DBconnection;
import model.exceptions.InsertException;

import java.util.Scanner;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Insert {

    public static void insertContact() throws InsertException {
        Scanner sc = new Scanner(System.in);

        System.out.print("Type the name: ");
        String name = sc.nextLine();

        System.out.print("Type the number: ");
        String number = sc.nextLine();

        System.out.print("Type the address: ");
        String address = sc.nextLine();

        try (Connection con = DBconnection.makeConnection()) {
            String query = "Insert into contacts (name,number,address) values (?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, number);
            ps.setString(3, address);
            ps.execute();

        } catch (SQLException e) {
            e.printStackTrace();
            throw new InsertException("Couldn't insert the contact on the list");
        }
    }
}
