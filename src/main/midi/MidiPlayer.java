package main.midi;
import javax.sound.midi.*;
public class MidiPlayer {

    private Synthesizer sangeetYantra;
    private MidiChannel swarChannel;
    private int layaDuration = 400; // Default = Madhya Laya

// Constructor

    public MidiPlayer() {

        try {

            sangeetYantra = MidiSystem.getSynthesizer();
            sangeetYantra.open();
            swarChannel = sangeetYantra.getChannels()[0];

        }
        catch (Exception e) {

            e.printStackTrace();

        }
    }

// Set Hindustani Instrument

    public void setVadya(String vadyaNaam) {

        try {

            int instrumentNumber = 0;
            switch (vadyaNaam) {
                case "Sitar":
                    instrumentNumber = 104;
                    break;
                case "Bansuri":
                    instrumentNumber = 73;
                    break;
                case "Sarangi":
                    instrumentNumber = 40;
                    break;
                case "Tanpura":
                    instrumentNumber = 48;
                    break;
                default:
                    instrumentNumber = 0;
            }

            // Ensure the selected instrument is available in the synth before switching program.
            Instrument[] instruments = sangeetYantra.getAvailableInstruments();
            if (instrumentNumber >= 0 && instrumentNumber < instruments.length) {
                sangeetYantra.loadInstrument(instruments[instrumentNumber]);
            }
            swarChannel.programChange(instrumentNumber);
        }
        catch (Exception e) {

            e.printStackTrace();

        }
    }

// Set Laya (Tempo)

    public void setLaya(String layaNaam) {

        switch (layaNaam) {

            case "Vilambit":
                layaDuration = 800;
                break;
            case "Madhya":
                layaDuration = 400;
                break;
            case "Drut":
                layaDuration = 200;
                break;
            default:
                layaDuration = 400;
        }
    }

// Play Swar

    public void playSwar(int swar) {

        try {

            int velocity = 100;
            swarChannel.noteOn(swar, velocity);
            Thread.sleep(layaDuration);
            swarChannel.noteOff(swar);

        }
        catch (Exception e) {

            e.printStackTrace();

        }
    }

// Pause

    public void viram(int duration) {

        try {

            Thread.sleep(duration);

        }
        catch (Exception e) {

            e.printStackTrace();

        }
    }

// Close synthesizer

    public void bandKaro() {

        if (sangeetYantra != null && sangeetYantra.isOpen()) {

            sangeetYantra.close();

        }
    }

}
