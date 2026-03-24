# Hindustani Sangeet Generator

A JavaFX application for generating music based on classical Hindustani raag patterns. The generator creates melodic sequences based on aroh (ascending) and avroh (descending) scales of various raags.

## Features

- **Raag Support**: Yaman, Bhairav, Bilawal (with extensibility for more)
- **Instrument Selection**: Sitar, Bansuri, Sarangi, Tanpura
- **Tempo Control**: Vilambit (slow), Madhya (medium), Drut (fast)
- **MIDI Synthesis**: Uses Java MIDI synthesizer for audio playback

## Requirements

- Java 23 or later
- JavaFX SDK 25.0.2 or later
- Windows/macOS/Linux

## Setup

1. **Download JavaFX SDK**: Get the appropriate build from [openjfx.io](https://openjfx.io)
2. **Set JavaFX path** in your IDE's module path configuration or use the command line.

## Compilation

```powershell
$FX="C:\Users\KIIT0001\Downloads\openjfx-25.0.2_windows-x64_bin-sdk\javafx-sdk-25.0.2\lib"
javac --module-path $FX --add-modules javafx.controls,javafx.fxml -d bin (Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName })
```

## Running the Application

```powershell
$FX="C:\Users\KIIT0001\Downloads\openjfx-25.0.2_windows-x64_bin-sdk\javafx-sdk-25.0.2\lib"
java --module-path "$FX;bin" --add-modules javafx.controls,javafx.fxml -m HindustaniSangeetGenerator/main.Main
```

## Usage

1. Enter a bandish (composition) using swar names: Sa, Re, Ga, Ma, Pa, Dha, Ni
2. Select a raag from the dropdown
3. Choose an instrument (vadya)
4. Select a tempo (laya)
5. Click "Sangeet utpann kariye" (Generate music)

### Example Bandish
```
Sa Re Ga Ma Pa Dha Ni Sa
```

## Project Structure

```
src/
├── main/
│   ├── Main.java                 # Application entry point
│   ├── generator/
│   │   └── MusicGenerator.java   # Bandish to MIDI conversion
│   ├── midi/
│   │   └── MidiPlayer.java       # MIDI synthesis and playback
│   ├── raag/
│   │   ├── Raag.java             # Raag data model
│   │   └── RaagDatabase.java     # Raag definitions
│   └── ui/
│       └── MainUI.java           # JavaFX user interface
└── module-info.java              # Module configuration
```

## License

MIT License - Feel free to use and modify.
