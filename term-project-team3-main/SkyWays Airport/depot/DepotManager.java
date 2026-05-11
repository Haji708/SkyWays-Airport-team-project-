package depot;
import java.util.HashMap;
import java.util.List;

import javax.swing.JLabel;

import Fleet.Aircraft;
import ground.IGroundService;

public class DepotManager{
   private HashMap<SupplyItem, Integer> supplies;
   private int budget = 20000;
   public DepotManager(){
      supplies = new HashMap<>();
      supplies.put(SupplyItem.FUEL, 3000);
      supplies.put(SupplyItem.MEALS, 100);
      supplies.put(SupplyItem.LUGGAGE_CARTS, 20);
   }
   public int getBudget(){
      return this.budget;
   }
   public int getFuel(){
      return supplies.get(SupplyItem.FUEL);
   }
   public int getMeals(){
      return supplies.get(SupplyItem.MEALS);
   }
   public int getLuggageCarts(){
      return supplies.get(SupplyItem.LUGGAGE_CARTS);
   }
   private void addToFuel(int amount){
      supplies.put(SupplyItem.FUEL, getFuel() + amount);
   }
   private void addToBudget(int amount){
      this.budget+=amount;
   }
   private void addToMeals(int amount){
      supplies.put(SupplyItem.MEALS, getMeals() + amount);
   }
   private void addToLuggageCarts(int amount){
      supplies.put(SupplyItem.LUGGAGE_CARTS, getLuggageCarts() + amount);
   }
   public void setResource(String resource, int amount){
      switch (resource) {
         case "BUDGET":
            this.budget = amount;
            break;

         case "FUEL":
            supplies.put(SupplyItem.FUEL,amount);
            break;

         case "MEALS":
            supplies.put(SupplyItem.MEALS,amount);
            break;

         case "LUGGAGE_CARTS":
            supplies.put(SupplyItem.LUGGAGE_CARTS,amount);
            break;
      }
   }
   public void useSupplies(Aircraft plane){
      addToFuel(-plane.getRequiredFuel());
      addToMeals(-plane.getRequiredMeals());
      addToLuggageCarts(-plane.getRequiredLuggage());
      addToBudget(plane.getReward());
   }
   public void serviceFlight(Aircraft plane,JLabel fuelLabel, JLabel budgetLabel,JLabel mealsLabel,JLabel luggageLabel){
      
      useSupplies(plane);
      fuelLabel.setText("Fuel: " + getFuel());
      budgetLabel.setText("Budget: " + getBudget());
      mealsLabel.setText("Meals: " + getMeals());
      luggageLabel.setText("Luggage: " +getLuggageCarts());
   }
   public String purchase(String supply,JLabel fuelLabel, JLabel budgetLabel,JLabel mealsLabel,JLabel luggageLabel){
      if(supply=="Fuel"){
         if(getBudget()<5000){
            return "Purchase Failed ,Insufficient Budget!\n";
         }
         addToFuel(1000);
         addToBudget(-5000);
         fuelLabel.setText("Fuel: " + getFuel());
         budgetLabel.setText("Budget: " + getBudget());
         return supply + " Purchase Successfull! Cost 5000.\n";
      }
      else if(supply=="Meals"){
         if(getBudget()<2000){
            return "Purchase Failed ,Insufficient Budget!\n";
         }
         addToMeals(50);
         addToBudget(-2000);
         mealsLabel.setText("Meals: " + getMeals());
         budgetLabel.setText("Budget: " + getBudget());
         return supply + " Purchase Successfull! Cost 2000.\n";
      }
      else if (supply == "Luggage Carts"){
         if(getBudget()<1000){
            return "Purchase Failed ,Insufficient Budget!\n";
         }
         addToLuggageCarts(10);
         addToBudget(-1000);
         budgetLabel.setText("Budget: " + getBudget());
         luggageLabel.setText("Luaggage: " + getLuggageCarts());
         return supply + " Purchase Successfull! Cost 1000.\n";
   
      }
      return "None\n";
   }
   public String toString(){
      return "Depot -> Fuel: " + getFuel() + ", Meals: " + getMeals() + ",Luggage: " + getLuggageCarts() + ",Budget: " + getBudget();
   }
}