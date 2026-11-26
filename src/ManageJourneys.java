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
    
    private final ArrayList<Journey> journeys;

    public ManageJourneys() {
        this.journeys = new ArrayList<>();
    }
    
    public void addJourney(Journey journey){
        journeys.add(journey);
    }

    public ArrayList<Journey> getJourneys() {
        return new ArrayList<>(journeys);
    }
    
    

    
}
