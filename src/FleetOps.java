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
}
