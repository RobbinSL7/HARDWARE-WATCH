import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;    // Required Import Declarations



public class Main {

    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        List<HardwareAsset> fleet = new ArrayList<>(); // Master Ledger Setup


        System.out.println("Welcome To Hardware-Watch");

        boolean systemActive = true;
        while (systemActive) {
            System.out.print("Options Menu: \n");
            System.out.print("1.addAsset, 2.displayFleet, 3.searchAsset, 4.updateAsset, 5. Exit) : ");

            String choice = scnr.nextLine().trim();

            switch (choice) {
                case "1" -> FleetOps.addAsset(fleet, scnr);
                case "2" -> System.out.println("Display Fleet coming soon.");
                case "3" -> System.out.println("Asset Search coming soon.");
                case "4" -> System.out.println("Update Asset coming soon.");
                case "5" -> systemActive = false;
                default -> System.out.println("Invalid choice.");

                  }

            }

                System.out.println("Exiting System,Thank You For Using Hardware-Watch!");

     }


        }





