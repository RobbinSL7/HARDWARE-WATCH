import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class FleetOps {

    public static void addAsset(List<HardwareAsset> fleet, Scanner scnr) {
        HardwareAsset item = new HardwareAsset();  // Outer Container Setup
        item.deviceState = new DeviceState();    // Inner Container Setup


        System.out.print("Enter Asset Tag: ");
        item.assetTag = scnr.nextLine().trim();

        System.out.print("Enter The Asset Category:");
        item.category = scnr.nextLine().trim();

        System.out.print("Enter the Asset Purchase Cost ($): ");
        item.purchaseCost = Double.parseDouble(scnr.nextLine().trim());

        System.out.print("Enter The Asset Status: ");
        item.deviceState.deploymentStatus = scnr.nextLine().trim();

        System.out.print("Enter The Assigned User: ");
        item.deviceState.assignedUser = scnr.nextLine().trim();

        fleet.add(item);
        System.out.println("Asset Successfully Logged");

    }

    public static void displayFleet(List<HardwareAsset> fleet, Scanner scnr) {
        if (fleet.isEmpty()) {
            System.out.println("No Assets Stored");
            return;

        }

        System.out.printf("%-10s | %-12s | %8s | %-10s | %-12s%n", "TAG", "CATEGORY", "COST", "STATUS", "ASSIGNED TO");
        System.out.println("------------------------------------------------------------------------------------------");

        for (int i = 0; i < fleet.size(); i++) {
            HardwareAsset asset = fleet.get(i);

            System.out.printf("%-10s | %-12s | %8.2f | %-10s | %-12s%n",
                    asset.assetTag, asset.category, asset.purchaseCost, asset.deviceState.deploymentStatus, asset.deviceState.assignedUser);



        }

    }


    public static void searchAsset(List<HardwareAsset> fleet, Scanner scnr) {
        if (fleet.isEmpty()) {
            System.out.println("No Assets Stored");
            return;
        }
        System.out.print("Enter Asset Tag: ");
        String searchTag = scnr.nextLine().trim();

        boolean found = false;

        for (int i = 0; i < fleet.size(); i++) {
            HardwareAsset asset = fleet.get(i);

            if (searchTag.equalsIgnoreCase(asset.assetTag)) {
                System.out.println("Asset Tag: " + asset.assetTag);
                System.out.println("Asset Category: " + asset.category);
                System.out.println("Asset Purchase Cost ($): " + asset.purchaseCost);
                System.out.println("Asset Status: " + asset.deviceState.deploymentStatus);
                System.out.println("Assigned User: " + asset.deviceState.assignedUser);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Asset not found.");
        }
    }

    public static void updateAsset(List<HardwareAsset> fleet, Scanner scnr) {
        if (fleet.isEmpty()) {
            System.out.println("No Assets Stored");

            return;
        }

        System.out.print("Enter the Tag of the Asset you would like to Update: ");
        String searchTag = scnr.nextLine().trim();

        boolean found = false;

        for (int i = 0; i < fleet.size(); i++) {
            HardwareAsset asset = fleet.get(i);

            if (searchTag.equalsIgnoreCase(asset.assetTag)) {


                System.out.print("Enter Asset Tag: ");
                asset.assetTag = scnr.nextLine().trim();

                System.out.print("Enter The Asset Category:");
                asset.category = scnr.nextLine().trim();

                System.out.print("Enter the Asset Purchase Cost ($): ");
                asset.purchaseCost = Double.parseDouble(scnr.nextLine().trim());

                System.out.print("Enter The Asset Status: ");
                asset.deviceState.deploymentStatus = scnr.nextLine().trim();

                System.out.print("Enter The Assigned User: ");
                asset.deviceState.assignedUser = scnr.nextLine().trim();

                found = true;
                break;

            }

        }

        if (!found) {
            System.out.println("Asset not found.");
        }

    }
}


















