package model.implementations;

import model.connection.DBconnection;
import model.exceptions.RemoveException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Remove {

    public static void removeContact() throws RemoveException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Type the id of the contact : ");
        Integer id = sc.nextInt();
        sc.nextLine();
        try(Connection con = DBconnection.makeConnection()) {
            String query = "delete from contacts where id = ?";
            var ps = con.prepareStatement(query);
            ps.setInt(1, id);
            ps.execute();
        } catch (SQLException e) {
            throw new RemoveException("Couldn't remove the contact");
        }
    }
}