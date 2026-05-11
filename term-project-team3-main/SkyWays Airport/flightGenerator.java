import java.util.Random;
import Fleet.*;
class flightGenerator{
    public static Aircraft generateFlight() {
        int type = new Random().nextInt(3);

        String flightNum = "AZ";
        for(int i = 0 ; i<4 ;i++){
            flightNum+= "" + (char)('0' + new Random().nextInt(10)); 
        }

        if (type == 0) return new CommercialJet(flightNum);
        else if (type == 1) return new CargoFreighter(flightNum);
        else return new PrivateCharter(flightNum);
         
    }
}