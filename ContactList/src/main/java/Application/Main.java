package Application;

import model.entities.*;
import model.connection.DBconnection;
import model.implementations.Insert;
import model.implementations.PrintList;
import model.implementations.Remove;
import model.implementations.Update;

import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true) {
            System.out.println("\n======Telephone List======\n");
            System.out.println("1- Insert contact");
            System.out.println("2- Remove contact");
            System.out.println("3- Update contact");
            System.out.println("4- List all the contacts");
            System.out.println("5- Search contact");
            System.out.println("6- Close Contact List");
            System.out.print("Choose an option: ");

            var option = sc.nextInt();
            sc.nextLine();


            switch(option){

                case 1:
                    Insert.insertContact();
                    break;

                case 2:
                    Remove.removeContact();
                    break;

                case 3:
                    Update.updateContact();
                    break;
                case 4:
                    PrintList.listAllContacts();
                    break;

                case 5:
                    System.out.println("Type the id of the contact you wanna search: ");
                    Integer id = sc.nextInt();
                    sc.nextLine();
                    PrintList.searchContact(id);
                    break;

                case 6:
                    System.out.println("Closing the Contact List...");
                    break;

                default:
                    System.out.println("\nInvalid option!!\n");

            }

        }
    }
}
