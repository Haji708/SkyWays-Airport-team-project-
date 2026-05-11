import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import javax.swing.DefaultListModel;
import javax.swing.JLabel;
import javax.swing.JTextArea;

import Fleet.Aircraft;
import Fleet.CargoFreighter;
import Fleet.CommercialJet;
import Fleet.PrivateCharter;
import depot.DepotManager;


public  class SaveLoadManager {
    public static  File saveFolder = new File("SkyWays Airport/save_states");
    File[] files = saveFolder.listFiles();
    private static int getSaveNumber() {
    if (!saveFolder.exists()) saveFolder.mkdirs();
    File[] files = saveFolder.listFiles();
    int max = 0;
    if (files != null) {
        for (File file : files) {
            String name = file.getName().replace("state", "").replace(".txt", "");
            try {
                int num = Integer.parseInt(name);
                max = Math.max(max, num);
            } catch (NumberFormatException e) { continue; }
        }
    }
    return max + 1; 
}
    public static void Save(DepotManager depot ,  QueueManager flights ,JTextArea logArea){
        try {
        if (!saveFolder.exists()) saveFolder.mkdirs();
        PrintWriter writer = new PrintWriter(new FileWriter("SkyWays Airport/save_states/state" + getSaveNumber() + ".txt"));
        writer.println("BUDGET");
        writer.println(depot.getBudget());
        writer.println("FUEL");
        writer.println(depot.getFuel());
        writer.println("MEALS");
        writer.println(depot.getMeals());
        writer.println("LUGGAGE_CARTS");
        writer.println(depot.getLuggageCarts());
        writer.println("QUEUE");
        for (FlightRequest f: flights.getAll()) {
            writer.println(f.aircraft.getType() + "," +
               f.aircraft.getFlightNumber() + "," +
               f.aircraft.getRequiredFuel() + "," +
               f.aircraft.getRequiredMeals() + "," +
               f.aircraft.getRequiredLuggage() +"," +
               f.aircraft.getReward()

               );

        } 
        writer.close();
        logArea.append("Save Successfull!\n" );
        } 
        catch (IOException e) {
        logArea.append("Error saving state\n" );
        }
    }
        public static void load(DepotManager depot, QueueManager flights, JTextArea logArea, String fileName) {
    try (BufferedReader reader = new BufferedReader(new FileReader("SkyWays Airport/save_states/" + fileName))) {
        String line;
        String section = "";
        for(int i =0; i<4 ;i++){
            section = reader.readLine();
            line = reader.readLine();
            line = line.trim(); section.trim();
            depot.setResource(section, Integer.parseInt(line) );
        }
        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty() || line.equals("QUEUE")) continue;
               
                    String[] data = line.split(",");
                    String type      = data[0];
                    String flightNum = data[1];
                    int Fuel = Integer.parseInt(data[2]);
                    int Meals = Integer.parseInt(data[3]);
                    int Luggage = Integer.parseInt(data[4]);
                    int Reward = Integer.parseInt(data[5]);
                    Aircraft aircraft;
                    switch (type) {
                        case "Commercial Jet":
                            aircraft = new CommercialJet(flightNum,Fuel,Meals,Luggage,Reward);
                            break;
                        case "Cargo Freighter":
                            aircraft = new CargoFreighter(flightNum,Fuel,Meals,Luggage,Reward);
                            break;
                        case "Private Charter":
                            aircraft = new PrivateCharter(flightNum,Fuel,Meals,Luggage,Reward);
                            break;
                        default:
                            continue;
                    }
                    flights.addFlight(new FlightRequest(aircraft));
                    
        }

        logArea.append("State loaded successfully!\n");

    } catch (IOException e) {
        logArea.append("Error loading state\n");
    }
}

}
