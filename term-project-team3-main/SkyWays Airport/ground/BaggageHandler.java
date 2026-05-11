package ground;
import Fleet.Aircraft;
import depot.DepotManager;

public class BaggageHandler implements IGroundService{
    public boolean canServiceFlight(Aircraft plane,DepotManager depot) {
        if(depot.getLuggageCarts()<plane.getRequiredLuggage()){
            return false;
        }
        return true;
    }
    public String serviceCrew(Aircraft plane){
        return "BaggageHandler is servicing flight " + plane.getFlightNumber();
    }
    public String failMessage(){
        return "Insufficient Luggage!";
    }

}