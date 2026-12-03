package transport;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author gabri
 */
public class Journey implements CalculateCo2 {
    private String transportType;
    private double distanceKm;
    private double emissionFactor;

    public Journey(String transportType, double distanceKm, double emissionFactor) {
        this.transportType = transportType;
        this.distanceKm = distanceKm;
        this.emissionFactor = emissionFactor;
    }

    public String getTransportType() {
        return transportType;
    }

    public void setTransportType(String transportType) {
        this.transportType = transportType;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(double distanceKm) {
        this.distanceKm = distanceKm;
    }

    public double getEmissionFactor() {
        return emissionFactor;
    }

    public void setEmissionFactor(double emissionFactor) {
        this.emissionFactor = emissionFactor;
    }
    
    @Override
    public double calculateEmissions(){
        
        if ("Walking".equalsIgnoreCase(transportType) || "Bike".equalsIgnoreCase(transportType)){ //makes an exception for Walking and Bike transport due to the fact they will not emit CO2
            return 0;
        }
        return distanceKm * emissionFactor; 
    }
 }
