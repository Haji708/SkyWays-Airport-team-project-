package Fleet;

import java.util.Random;

public class CargoFreighter extends Aircraft{
    public CargoFreighter(String flightNumber) {
        this.flightNumber = flightNumber;
        this.requiredFuel = 800 +  new Random().nextInt(500);
        this.requiredMeals = new Random().nextInt(5);
        this.requiredLuggage = +  new Random().nextInt(5);
        this.reward = 6000+  new Random().nextInt(1500);
    }
    public CargoFreighter(String flightNumber,int requiredFuel,int requiredMeals , int requiredLuggage , int reward) {
        this.flightNumber = flightNumber;
        this.requiredFuel = requiredFuel;
        this.requiredMeals = requiredMeals;
        this.requiredLuggage = requiredLuggage;
        this.reward = reward;
    }
    public String getType(){return "Cargo Freighter";}
}