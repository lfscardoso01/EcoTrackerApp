package energy;

import java.util.ArrayList;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Manages appliances and saves/loads their data.
 * @author paulo
 */
public class ApplianceManager {

    private ArrayList<Appliance> appliances;

    // Creates the list and loads saved records if the file exists.
    public ApplianceManager() {
        appliances = new ArrayList<>();

        if (Files.exists(Path.of("energy-appliances.txt"))) {
            try {
                loadFromFile();
            } catch (IOException ex) {
                javax.swing.JOptionPane.showMessageDialog(null,
                        "Could not load appliances: " + ex.getMessage());
            }
        }
    }

    public void addAppliance(Appliance appliance) {
        appliances.add(appliance);
    }

    public ArrayList<Appliance> getAllAppliances() {
        return new ArrayList<>(appliances);
    }

    public Appliance searchAppliance(String name) {
        for (Appliance appliance : appliances) {
            if (appliance.getName().equalsIgnoreCase(name)) {
                return appliance;
            }
        }

        return null;
    }

    public boolean deleteAppliances(String name) {
        Appliance appliance = searchAppliance(name);

        if (appliance != null) {
            appliances.remove(appliance);
            return true;
        }

        return false;
    }

    // Saves each appliance as one line in a text file.
    public void saveToFile() throws IOException {
        ArrayList<String> lines = new ArrayList<>();

        for (Appliance appliance : appliances) {
            String name = appliance.getName();

            // Prevent names from interfering with the file format.
            if (name.contains(";") || name.contains("\n")
                    || name.contains("\r")) {
                throw new IOException(
                        "Names cannot contain semicolons or line breaks.");
            }

            String data = name + ";"
                    + appliance.getPowerWatts() + ";"
                    + appliance.getHoursPerDay();

            if (appliance instanceof HeatingAppliance) {
                HeatingAppliance heater = (HeatingAppliance) appliance;

                lines.add("HeatingAppliance;" + data + ";"
                        + heater.getHeatingProportion());
            } else {
                lines.add("Appliance;" + data);
            }
        }

        Files.write(Path.of("energy-appliances.txt"), lines);
    }

    // Reads the file and recreates the saved appliances.
    public void loadFromFile() throws IOException {
        ArrayList<Appliance> loaded = new ArrayList<>();

        try {
            for (String line : Files.readAllLines(
                    Path.of("energy-appliances.txt"))) {

                String[] data = line.split(";", -1);

                String name = data[1];
                double power = Double.parseDouble(data[2]);
                double hours = Double.parseDouble(data[3]);

                if (data[0].equals("HeatingAppliance")) {
                    double proportion = Double.parseDouble(data[4]);

                    loaded.add(new HeatingAppliance(
                            name, power, hours, proportion));

                } else if (data[0].equals("Appliance")) {
                    loaded.add(new Appliance(name, power, hours));

                } else {
                    throw new IOException("Unknown appliance type.");
                }
            }
        } catch (NumberFormatException | IndexOutOfBoundsException ex) {
            throw new IOException("Invalid data in the file.", ex);
        }

        // Replace the current list only after reading successfully.
        appliances = loaded;
    }
}