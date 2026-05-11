package ground;
import Fleet.Aircraft;
import depot.DepotManager;

public interface IGroundService{
    boolean canServiceFlight(Aircraft plane,DepotManager depot);
    String serviceCrew(Aircraft plane);
    String failMessage();
}