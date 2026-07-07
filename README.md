# Music Player

A simple console-based music player written in Java, built while learning the language.

## What it does

Loads a `.wav` audio file and gives the user a menu to control
playback:

- `P` — Play
- `S` — Stop
- `R` — Rewind to the start
- `Q` — Quit

## What I learned

- Playing audio with the `javax.sound.sampled` API (`Clip`,
  `AudioInputStream`)
- Using try-with-resources to manage multiple resources at once
- Switch expressions for menu handling
- Using `finally` to guarantee cleanup code runs

## Files

- `Main.java` — the player logic
- Audio file (`.wav`) used for playback

## How to run

Make sure the `.wav` file is in the path referenced in `Main.java`
(currently `src\Jaguar in the Mist - Chris Haugen.wav`), then:

```bash
javac Main.java
java Main
```
