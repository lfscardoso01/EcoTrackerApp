/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package water;

// Allows water records to be saved to a file.
import java.io.Serializable;

/**
 * Stores the details of a water consumption record.
 * Student: Luiz Cardoso
 * @author lfscardoso
 */
public class WaterActivity implements Serializable {

    // Identifies this version of the class when records are saved or loaded.
    private static final long serialVersionUID = 1L;

    // Stores the details of one water record.
    private int id;
    private String date;
    private double duration;
    private double volume;

    public WaterActivity(int id, String date, double duration, double volume) {
        // Sets the values when a new record is created.
        this.id = id;
        this.date = date;
        this.duration = duration;
        this.volume = volume;
    }

    // Gets the record ID.
    public int getId() {
        return id;
    }

    // Gets the activity date.
    public String getDate() {
        return date;
    }

    // Gets the duration in minutes.
    public double getDuration() {
        return duration;
    }

    // Gets the water volume in litres.
    public double getVolume() {
        return volume;
    }

    // Changes the record ID.
    public void setId(int id) {
        this.id = id;
    }

    // Changes the activity date.
    public void setDate(String date) {
        this.date = date;
    }

    // Changes the duration.
    public void setDuration(double duration) {
        this.duration = duration;
    }

    // Changes the water volume.
    public void setVolume(double volume) {
        this.volume = volume;
    }

    // Returns the record details as text.
    public String displayInfo() {
        return "ID" + id
                + "\nDate: " + date
                + "\nDuration: " + duration + " minutes"
                + "\nWater volume: " + volume + " litres";
    }
}
