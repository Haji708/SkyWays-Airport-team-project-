package Fleet;
abstract public class Aircraft {
    protected String flightNumber;
    protected int requiredFuel;
    protected int requiredMeals;
    protected int reward;
    protected int requiredLuggage;
    public String getFlightNumber() { return flightNumber; }
    public int getRequiredFuel() { return requiredFuel; }
    public int getRequiredMeals() { return requiredMeals; }
    public int getReward() { return reward; }
    public int getRequiredLuggage() { return requiredLuggage; }
    public abstract String getType();
}