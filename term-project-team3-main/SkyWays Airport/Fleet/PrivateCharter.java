package Fleet;

import java.util.Random;

public class PrivateCharter extends Aircraft{
    public PrivateCharter(String flightNumber) {
        this.flightNumber = flightNumber;
        this.requiredFuel = 200 +  new Random().nextInt(100); 
        this.requiredMeals = 5+  new Random().nextInt(5);
        this.requiredLuggage = 2+  new Random().nextInt(4);
        this.reward = 4000+  new Random().nextInt(800);
    }
    public PrivateCharter(String flightNumber,int requiredFuel,int requiredMeals , int requiredLuggage , int reward) {
        this.flightNumber = flightNumber;
        this.requiredFuel = requiredFuel;
        this.requiredMeals = requiredMeals;
        this.requiredLuggage = requiredLuggage;
        this.reward = reward;
    }
    public String getType(){return "Private Charter";}
}