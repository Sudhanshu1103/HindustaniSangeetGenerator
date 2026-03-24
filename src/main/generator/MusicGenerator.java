package main.generator;
import main.midi.MidiPlayer;
import main.raag.RaagDatabase;
import java.util.HashMap;
import java.util.Map;

public class MusicGenerator {

    private MidiPlayer vadak;
    private Map<String, Integer> swarMap = new HashMap<>();

// Constructor
    public MusicGenerator() {

        vadak = new MidiPlayer();
        initializeSwarMap();

    }
//Initialize Swar Mapping

    private void initializeSwarMap() {

        swarMap.put("Sa", 0);
        swarMap.put("Re", 1);
        swarMap.put("Ga", 2);
        swarMap.put("Ma", 3);
        swarMap.put("Pa", 4);
        swarMap.put("Dha", 5);
        swarMap.put("Ni", 6);

    }

// Set Vadya(Instrument)
    public void setVadya(String vadyaNaam) {

        vadak.setVadya(vadyaNaam);

    }

// Set Laya (Tempo)

    public void setLaya(String layaNaam) {

        vadak.setLaya(layaNaam);

    }

// Generate Music using Aroh–Avroh

    public boolean utpannKaro(String bandish, String raagNaam) {

        int[] aroh = RaagDatabase.getAroh(raagNaam);
        int[] avroh = RaagDatabase.getAvroh(raagNaam);

        if (aroh == null || avroh == null) {

            System.out.println("Raag nahi mila.");
            return false;

        }

        String[] shabd = bandish.split(" ");
        boolean arohChal = true;
        int bajayeGayeSwar = 0;
        for (String akshar : shabd) {
// comma = viram
            if (akshar.contains(",")) {

                vadak.viram(400);

                akshar = akshar.replace(",", "");

            }

            String normalizedAkshar = normalizeSwar(akshar);
            Integer swarIndex = swarMap.get(normalizedAkshar);

            if (swarIndex == null) {

                vadak.viram(200);
                continue;

            }

            int swar;

            if (arohChal) {

                swar = aroh[swarIndex];

            }
            else {

                swar = avroh[swarIndex];

            }

            vadak.playSwar(swar);
            bajayeGayeSwar++;

            arohChal = !arohChal;

        }

        return bajayeGayeSwar > 0;

    }

    private String normalizeSwar(String akshar) {

        if (akshar == null) {
            return "";
        }

        String safAkshar = akshar.replaceAll("[^A-Za-z]", "").trim();
        if (safAkshar.isEmpty()) {
            return "";
        }

        String lower = safAkshar.toLowerCase();
        return Character.toUpperCase(lower.charAt(0)) + lower.substring(1);

    }

// Close player

    public void bandKaro() {

        vadak.bandKaro();

    }

}
