/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package water;

// Stores the water records in a list.
import java.util.ArrayList;

// Reads and checks dates.
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

// Saves and loads records using a file.
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

/**
 * Manages water records and creates reports.
 * @author lfscardoso
 */
public class WaterActivityManager {

    // Holds the cold and hot water records.
    private ArrayList<WaterActivity> activities;

    public WaterActivityManager() {
        // Creates an empty list.
        activities = new ArrayList<>();
    }

    // Adds a new record to the list.
    public void addActivity(WaterActivity activity) {
        activities.add(activity);
    }

    // Gets the details of all records.
    public String displayActivities() {

        // Shows a message when there are no records.
        if (activities.isEmpty()) {
            return "No water activities recorded.";
        }

        String result = "";

        // Adds the details of each record to the text.
        for (WaterActivity activity : activities) {
            result += activity.displayInfo() + "\n";
        }

        return result;
    }

    // Looks for a record with the given ID.
    public WaterActivity searchActivity(int id) {
        for (WaterActivity activity : activities) {

            // Returns the record when the ID matches.
            if (activity.getId() == id) {
                return activity;
            }
        }

        // No record was found.
        return null;
    }

    // Deletes a record with the given ID.
    public boolean deleteActivity(int id) {
        // Looks for the record first.
        WaterActivity activity = searchActivity(id);

        if (activity != null) {
            // Removes the record and confirms the deletion.
            activities.remove(activity);
            return true;
        }

        // The record was not found.
        return false;
    }

    // Saves all records to a file.
    public void saveToFile() throws IOException {
        // Opens the file and closes it automatically after saving.
        try (ObjectOutputStream output =
                new ObjectOutputStream(
                        new FileOutputStream("waterActivities.dat"))) {

            // Saves the whole list, replacing the previous saved list.
            output.writeObject(activities);
        }
    }

    // Loads the records from the saved file.
    public void loadFromFile() throws IOException, ClassNotFoundException {
        // Opens the file and closes it automatically after reading.
        try (ObjectInputStream input =
                new ObjectInputStream(
                        new FileInputStream("waterActivities.dat"))) {

            // Replaces the current list with the saved records.
            activities = (ArrayList<WaterActivity>) input.readObject();
        }
    }

    // Creates a report for the selected period.
    public String generateReport(String startDate, String endDate) {

        // Sets the date format and rejects impossible dates.
        DateTimeFormatter format = DateTimeFormatter
                .ofPattern("dd-MM-uuuu")
                .withResolverStyle(ResolverStyle.STRICT);

        // Changes the entered text into dates.
        LocalDate start = LocalDate.parse(startDate.trim(), format);
        LocalDate end = LocalDate.parse(endDate.trim(), format);

        // Stops the report if the dates are in the wrong order.
        if (end.isBefore(start)) {
            throw new IllegalArgumentException(
                    "End date cannot be before start date.");
        }

        // Starts the totals at zero.
        double totalVolume = 0;
        double totalEmissions = 0;
        int count = 0;

        // Checks the date of each record.
        for (WaterActivity activity : activities) {
            LocalDate date = LocalDate.parse(activity.getDate(), format);

            // Includes records between the dates, including both end dates.
            if (!date.isBefore(start) && !date.isAfter(end)) {
                totalVolume += activity.getVolume();
                count++;

                // Adds heating emissions only for hot water records.
                if (activity instanceof HotWaterActivity) {
                    HotWaterActivity hotWater = (HotWaterActivity) activity;
                    totalEmissions += hotWater.calculateCarbonEmissions();
                }
            }
        }

        // Returns the report text with the totals.
        return "Report period: " + startDate + " to " + endDate
                + "\nNumber of records: " + count
                + "\nTotal water consumption: " + totalVolume + " litres"
                + "\nEstimated heating emissions: "
                + totalEmissions + " kg CO2e";
    }
}
