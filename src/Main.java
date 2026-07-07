import javax.sound.sampled.*;
import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        String PATH = "src\\Jaguar in the Mist - Chris Haugen.wav";
        File file = new File(PATH);

        try(Scanner sc = new Scanner(System.in);
            AudioInputStream song = AudioSystem.getAudioInputStream(file)){
            Clip clip = AudioSystem.getClip();
            clip.open(song);
            String response ="";
            while (!response.equals("Q")){
                System.out.println("P = Play");
                System.out.println("S = Stop");
                System.out.println("R = Rest");
                System.out.println("Q = Quit");

                System.out.println("Enter your Choice: ");

                response = sc.next().toUpperCase();


                switch (response){
                    case "P" -> clip.start();
                    case "S" -> clip.stop();
                    case "R" -> clip.setMicrosecondPosition(0);
                    case "Q" -> clip.close();
                    default -> System.out.println("Invalid Choice!");
                }


            }
        }
        catch (UnsupportedAudioFileException e){
            System.out.println("Audio File is not Supported");
        }
        catch (LineUnavailableException e){
            System.out.println("Unable to Access Audio File is not Supported");
        }
        catch (FileNotFoundException e){
            System.out.println("Could not locate the Audio File");
        }
        catch (IOException e){
            System.out.println("Something went wrong!!");
        }
        finally {
            System.out.println("Bye");
        }
    }
}