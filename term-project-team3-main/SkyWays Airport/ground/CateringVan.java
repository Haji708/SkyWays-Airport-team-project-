package ground;
import Fleet.Aircraft;
import depot.DepotManager;

public class CateringVan implements IGroundService{
    public boolean canServiceFlight(Aircraft plane,DepotManager depot) {
        if(depot.getMeals()<plane.getRequiredMeals()){
            return false;
        }
        return true;
    }
    public String serviceCrew(Aircraft plane){
        return "CateringVan is servicing flight " + plane.getFlightNumber();
    }
    public String failMessage(){
        return "Insufficient Meals!";
    }

}