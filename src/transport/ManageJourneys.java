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

    
}
