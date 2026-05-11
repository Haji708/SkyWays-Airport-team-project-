import javax.swing.*;

import Fleet.Aircraft;

import java.util.ArrayList;
import depot.DepotManager;
import depot.SupplyItem;
import ground.BaggageHandler;
import ground.CateringVan;
import ground.FuelingTruck;
import ground.IGroundService;
import java.util.List;
import java.awt.*;
import java.io.File;


public class MainApp {
    public static int GenerationDelay = 7000;
    public static int FirstGenerationDelay = 1000;
    public static void main(String[] args) {
        QueueManager flights = new QueueManager();
        List<IGroundService> crews = new ArrayList<>();
        crews.add(new FuelingTruck());
        crews.add(new CateringVan());
        crews.add(new BaggageHandler());
        DepotManager depot = new DepotManager();

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("SkyWays Airport");
            frame.setSize(900, 600);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());
            
            JMenuBar menuBar = new JMenuBar();
            JMenu fileMenu = new JMenu("File");
            JMenuItem saveItem = new JMenuItem("Save State");
            JMenuItem loadItem = new JMenuItem("Load State");



           
            JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));

            JLabel fuelLabel = new JLabel("Fuel: " + depot.getFuel());
            JLabel mealsLabel = new JLabel("Meals: "+depot.getMeals());
            JLabel budgetLabel = new JLabel("Budget: "+ depot.getBudget());
            JLabel luggageLabel = new JLabel("Luggage: "+ depot.getLuggageCarts());
            topPanel.add(fuelLabel);
            topPanel.add(mealsLabel);
            topPanel.add(budgetLabel);
            topPanel.add(luggageLabel);
            frame.add(topPanel, BorderLayout.NORTH);

            
            DefaultListModel<String> flightsMenu = new DefaultListModel<>();
            JList<String> queueList = new JList<>(flightsMenu);

            JScrollPane queueScroll = new JScrollPane(queueList);
            queueScroll.setPreferredSize(new Dimension(500, 0));

            frame.add(queueScroll, BorderLayout.WEST);

            
            JPanel centerPanel = new JPanel();
            centerPanel.setLayout(new GridLayout(6, 1, 10, 10));

            JButton processBtn = new JButton("Clear Next Flight");
            JButton skipBtn = new JButton("Skip Flight");
            String[] supplies = {"Fuel", "Meals","Luggage Carts"};
            JComboBox<String> supplyDropdown = new JComboBox<>(supplies);

            JButton purchaseBtn = new JButton("Purchase Cargo");

            centerPanel.add(new JLabel("Select Supply:"));
            centerPanel.add(supplyDropdown);
            centerPanel.add(purchaseBtn);

            centerPanel.add(processBtn);
            centerPanel.add(skipBtn);

            frame.add(centerPanel, BorderLayout.CENTER);

            
            JTextArea logArea = new JTextArea();
            logArea.setEditable(false);

            JScrollPane logScroll = new JScrollPane(logArea);
            logScroll.setPreferredSize(new Dimension(0, 180));
            frame.add(logScroll, BorderLayout.SOUTH);

            saveItem.addActionListener(e -> {
                SaveLoadManager.Save(depot, flights, logArea);
            });

            loadItem.addActionListener(e -> {
                File saveFolder = new File("SkyWays Airport/save_states");
                File[] files = saveFolder.listFiles();

                if (files == null || files.length == 0) {
                    JOptionPane.showMessageDialog(frame, "No save files found!");
                    return;
                }

                String[] fileNames = new String[files.length];
                for (int i = 0; i < files.length; i++) {
                    fileNames[i] = files[i].getName();
                }

    
                String chosen = (String) JOptionPane.showInputDialog(
                    frame,
                    "Choose a save file:",
                    "Load State",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    fileNames,
                    fileNames[0]
                );

                if (chosen != null) {
                    flights.clear();
                    logArea.setText("");
                    SaveLoadManager.load(depot, flights, logArea, chosen);
                    fuelLabel.setText("Fuel: " + depot.getFuel());
                    budgetLabel.setText("Budget: " + depot.getBudget());
                    mealsLabel.setText("Meals: " + depot.getMeals());
                    luggageLabel.setText("Luggage: " + depot.getLuggageCarts());
                    flightsMenu.clear();
                    for (FlightRequest f : flights.getAll()) {
                        flightsMenu.addElement(f.queueMessage()+"\n");
                    }
                }
            });


            fileMenu.add(saveItem);
            fileMenu.addSeparator(); 
            fileMenu.add(loadItem);
            menuBar.add(fileMenu);
            frame.setJMenuBar(menuBar);

            Timer timer = new Timer(GenerationDelay, null);
            timer.setInitialDelay(FirstGenerationDelay);  
            timer.addActionListener(e -> {
                FlightRequest event = new FlightRequest(flightGenerator.generateFlight());
                flights.addFlight(event);
                logArea.append(event.toString() + "\n");
                flightsMenu.addElement(event.queueMessage()+"\n");

                if (flights.getSize() >= 15) {
                timer.stop();
                logArea.append("GAME OVER: Airport overwhelmed, too many flights waiting!\n");
                processBtn.setEnabled(false);
                purchaseBtn.setEnabled(false);
                skipBtn.setEnabled(false);
                } 

            });
            timer.start();
           

            
            
            processBtn.addActionListener(e -> {
                if (flights.isEmpty()) {
                    logArea.append("No flights to process\n");
                    return;
                }
                
                flightsMenu.remove(0);
                FlightRequest next = flights.getNext();
                Aircraft plane = next.aircraft;
                for(IGroundService crew : crews){
                    if(crew.canServiceFlight(plane, depot)==false){
                        logArea.append("Failed to process Flight" + plane.getFlightNumber() + " , " + crew.failMessage() + "\n");

                        return;
                    }
                }
                
                depot.serviceFlight(plane,fuelLabel, budgetLabel, mealsLabel ,luggageLabel);
                logArea.append("Flight " + plane.getFlightNumber() + " Cleared Successfully! Reward: " + plane.getReward() + "\n");
                

            });

            skipBtn.addActionListener(e -> {
                if (flightsMenu.isEmpty()) return;

                String flight = flightsMenu.remove(0);
                flightsMenu.addElement(flight);

                logArea.append("Skipped and Added to the back of the queue: " + flight + "\n");
            });

            purchaseBtn.addActionListener(e -> {

                String selected = (String) supplyDropdown.getSelectedItem();
                logArea.append(depot.purchase(selected,fuelLabel,budgetLabel,mealsLabel,luggageLabel));    
            }); 

        

           
             frame.setVisible(true);

        });
    }
}
