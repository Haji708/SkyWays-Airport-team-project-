package Fleet;
import java.util.Random;
public class CommercialJet extends Aircraft {
    public CommercialJet(String flightNumber) {
        this.flightNumber = flightNumber;
        this.requiredFuel = 500 +  new Random().nextInt(200);
        this.requiredMeals = 20 + new Random().nextInt(20);
        this.requiredLuggage = 5 + new Random().nextInt(10);
        this.reward = 8000 + new Random().nextInt(1000);
    }
     public CommercialJet(String flightNumber,int requiredFuel,int requiredMeals , int requiredLuggage , int reward) {
        this.flightNumber = flightNumber;
        this.requiredFuel = requiredFuel;
        this.requiredMeals = requiredMeals;
        this.requiredLuggage = requiredLuggage;
        this.reward = reward;
    }
    public String getType(){return "Commercial Jet";}
}