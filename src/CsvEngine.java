import java.util.List;
import java.io.IOException;
import java.io.PrintWriter;

public class CsvEngine {

    public static void saveFleet(List<HardwareAsset> fleet) {
        if (fleet.isEmpty()) {
            System.out.println("No Assets Stored");
            return;
        }

        try (PrintWriter writer = new PrintWriter("inventory.csv")) {
            for (int i = 0; i < fleet.size(); i++) {
                HardwareAsset asset = fleet.get(i);
                writer.println(asset.assetTag + "," + asset.category + "," + asset.purchaseCost + ","
                        + asset.deviceState.deploymentStatus + "," + asset.deviceState.assignedUser);
            }
            System.out.println("Fleet saved to inventory.csv");
        } catch (IOException e) {
            System.out.println("Error Exporting Fleet: " + e.getMessage());
        }
    }
}
