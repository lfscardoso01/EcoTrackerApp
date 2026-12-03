package transport;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author gabri
 */
public class CarJourney extends Journey{
    
   private int occupants;
   
   public CarJourney(double distanceKm, double emissionFactor, int occupants){
       super("Car", distanceKm, emissionFactor);
       
       if(occupants < 1){
           throw new IllegalArgumentException("Number of occupants cant be lesser than 1");
       }

   
   this.occupants = occupants;
   
    }
   public int getOccupants(){
       return occupants;
   }
   
   @Override
   public double calculateEmissions(){
       return super.calculateEmissions() / occupants;
       
   }
   
    
 
    
}
