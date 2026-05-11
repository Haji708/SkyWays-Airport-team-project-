package ground;
import Fleet.Aircraft;
import depot.DepotManager;

public class FuelingTruck implements IGroundService{
    public boolean canServiceFlight(Aircraft plane,DepotManager depot) {
        if(depot.getFuel()<plane.getRequiredFuel()){
            return false;
        }
        return true;
    }
    public String serviceCrew(Aircraft plane){
        return "FuelingTruck is servicing flight " + plane.getFlightNumber();
    }
    public String failMessage(){
        return "Insufficient Fuel!";
    }
}