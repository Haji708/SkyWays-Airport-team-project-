import Fleet.*;
class FlightRequest{
    public Aircraft aircraft;
    public FlightRequest(Aircraft aircraft){
        this.aircraft = aircraft;
    }
    public String queueMessage(){
        return this.aircraft.getFlightNumber() +"," + this.aircraft.getType() + "| Required : Fuel " + this.aircraft.getRequiredFuel() +" ,Meals " + this.aircraft.getRequiredMeals() + " ,Luggage " + this.aircraft.getRequiredLuggage(); 
    }
    public String toString(){
        return "New Arrival : " + this.aircraft.getFlightNumber() +"," + this.aircraft.getType(); 
    }
}