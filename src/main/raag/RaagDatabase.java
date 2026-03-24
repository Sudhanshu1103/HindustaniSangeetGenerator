package main.raag;
import java.util.HashMap;
import java.util.Map;

public class RaagDatabase {

    private static Map<String, Raag> raagSuchi = new HashMap<>();
    static {

// Raag Yaman

        int[] yamanAroh = {
                60, // Sa
                62, // Re
                64, // Ga
                66, // Ma Tivra
                67, // Pa
                69, // Dha
                71, // Ni
                72  // Sa
        };

        int[] yamanAvroh = {
                72,
                71,
                69,
                67,
                66,
                64,
                62,
                60
        };

        raagSuchi.put("Yaman",
                new Raag("Yaman", yamanAroh, yamanAvroh));

// Raag Bhairav

        int[] bhairavAroh = {
                60,
                61,
                64,
                65,
                67,
                68,
                71,
                72
        };

        int[] bhairavAvroh = {
                72,
                71,
                68,
                67,
                65,
                64,
                61,
                60
        };

        raagSuchi.put("Bhairav",
                new Raag("Bhairav", bhairavAroh, bhairavAvroh));

// Raag Bilawal

        int[] bilawalAroh = {
                60,
                62,
                64,
                65,
                67,
                69,
                71,
                72
        };

        int[] bilawalAvroh = {
                72,
                71,
                69,
                67,
                65,
                64,
                62,
                60
        };

        raagSuchi.put("Bilawal",
                new Raag("Bilawal", bilawalAroh, bilawalAvroh));

    }

// Get full raag

    public static Raag getRaag(String raagNaam) {

        return raagSuchi.get(raagNaam);

    }

// Get aroh

    public static int[] getAroh(String raagNaam) {

        Raag raag = raagSuchi.get(raagNaam);

        if (raag != null)
            return raag.getAroh();

        return null;
    }

// Get avroh

    public static int[] getAvroh(String raagNaam) {

        Raag raag = raagSuchi.get(raagNaam);

        if (raag != null)
            return raag.getAvroh();

        return null;
    }
}



