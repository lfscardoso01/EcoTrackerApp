package transport;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author gabri
 */
import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
public class ManageJourneys {
    
    //this section stores journey objects while app is running
    
    private final ArrayList<Journey> journeys;

    public ManageJourneys() {
        
        //Empty list for managers (constructor)
        
        this.journeys = new ArrayList<>();
    }
    
    public void addJourney(Journey journey){
        journeys.add(journey);
        
        //adding journey into list, then return a copy of the list, not changing the original
    }

    public ArrayList<Journey> getJourneys() { 
        
        return new ArrayList<>(journeys);
    }
    
    public ArrayList<Journey> searchJourneys(String transportType){
        //locate journeys that has the selected transport type
        
        ArrayList<Journey> results = new ArrayList<>();
        //builds a different list that has a journey matched to transport type
        
        //goes through each jorney stored in manager
        for (Journey journey : journeys){
            if(journey.getTransportType().equalsIgnoreCase(transportType.trim())){ //removes spaces from beggining and end of string and ignores up/lower case
                results.add(journey);
                //return the maches and add it into a list
            }
        }
        
       return results;
    }
    
    public boolean delJourney(Journey journey){
        //returns true if it succesfully find a journey from the list OR returns false if journey was not found
        return journeys.remove(journey);
    }
    //saving journey to text file and replacing older contents
    public void saveJourneys() throws IOException{
        
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("journeys.txt"))){
            for(Journey journey : journeys){
                int occupants = 1;
                
                //preserving number of occupants for car
                if(journey instanceof CarJourney){
                    CarJourney car = (CarJourney) journey;
                    occupants = car.getOccupants();
                }
                writer.write(
                journey.getTransportType() + ";"
                + journey.getDistanceKm() + ";"
                + journey.getEmissionFactor() + ";"
                +occupants);
                
                writer.newLine();
            }
        }
    }
    
    //Load journeys from the file and replace current list
    public void loadJourneys() throws IOException{
        
        ArrayList<Journey> loadedJourneys = new ArrayList<>();
        
        try(BufferedReader reader = new BufferedReader(new FileReader("journeys.txt"))){
            
            String line = reader.readLine();
            
            while (line != null){
                String[] parts = line.split(";", -1);
                
                if (parts.length != 4){
                    throw new IOException("Invalid journey record in file");
                }
                
                try{
                    String transport = parts[0].trim();
                    double distance = Double.parseDouble(parts[1]);
                    double factor = Double.parseDouble(parts[2]);
                    int occupants = Integer.parseInt(parts[3]);
                    
                    if(transport.isEmpty() || !Double.isFinite(distance) || distance <= 0
                            || !Double.isFinite(factor) || factor < 0
                            || occupants < 1){
                        throw new IllegalArgumentException("Invalid values for journey");
                    }
                    
                    Journey journey;
                    
                    //re-make the correct type of journey
                    if("Car".equalsIgnoreCase(transport)){
                        journey = new CarJourney(distance, factor, occupants);
                    }else{
                        journey = new Journey(transport, distance, factor);
                    }
                    
                    loadedJourneys.add(journey);
                    
                }catch (IllegalArgumentException error){
                    throw new IOException("Invalid journey values in the file", error);
                }
                
                line = reader.readLine();
            }
        }
      
        //Only replace list after the file loads completely
        journeys.clear();
        journeys.addAll(loadedJourneys);
    }

    
}
