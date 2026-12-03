/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package water;

/**
 * Stores a hot water record and calculates its heating impact.
 * @author lfscardoso
 */
public class HotWaterActivity extends WaterActivity implements CarbonCalculate {

    // Stores the water temperatures and emission factor.
    private double initialTemperature;
    private double finalTemperature;
    private double emissionFactor;

    public HotWaterActivity(int id, String date,
            double duration, double volume,
            double initialTemperature, double finalTemperature,
            double emissionFactor) {

        // Sets the common water details in the parent class.
        super(id, date, duration, volume);

        // Sets the extra details for hot water.
        this.initialTemperature = initialTemperature;
        this.finalTemperature = finalTemperature;
        this.emissionFactor = emissionFactor;
    }

    // Changes the initial temperature.
    public void setInitialTemperature(double initialTemperature) {
        this.initialTemperature = initialTemperature;
    }

    // Changes the final temperature.
    public void setFinalTemperature(double finalTemperature) {
        this.finalTemperature = finalTemperature;
    }

    // Changes the emission factor.
    public void setEmissionFactor(double emissionFactor) {
        this.emissionFactor = emissionFactor;
    }

    // Gets the initial temperature.
    public double getInitialTemperature() {
        return initialTemperature;
    }

    // Gets the final temperature.
    public double getFinalTemperature() {
        return finalTemperature;
    }

    // Gets the emission factor.
    public double getEmissionFactor() {
        return emissionFactor;
    }

    // Estimates the energy needed to heat the water, in kWh.
    public double calculateHeatingEnergy() {
        // Finds how much the water temperature increased.
        double temperatureDifference =
                finalTemperature - initialTemperature;

        // Uses the volume and temperature increase to estimate energy.
        // Dividing by 3600000 converts the result from joules to kWh.
        return getVolume() * 4186 * temperatureDifference / 3600000;
    }

    // Estimates emissions using the heating energy and emission factor.
    @Override
    public double calculateCarbonEmissions() {
        return calculateHeatingEnergy() * emissionFactor;
    }

    // Adds the heating details to the common water details.
    @Override
    public String displayInfo() {
        // Shows energy and emissions with two decimal places.
        return super.displayInfo()
                + "\nInitial Temperature: " + initialTemperature + " C "
                + "\nFinal Temperature: " + finalTemperature + " C "
                + "\nEnergy: "
                + String.format("%.2f", calculateHeatingEnergy()) + " kWh"
                + "\nCarbon Emission: "
                + String.format("%.2f", calculateCarbonEmissions()) + " kg CO2e ";
    }
}

    
  