import java.io.IOException;
import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.sound.sampled.Clip;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.LineUnavailableException;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class ConsoleMusicPlayer {
    public static void main(String[] args){

        String filePath = "C:\\Users\\Admin\\OneDrive\\Desktop\\emily.au";
        File file = new File(filePath);

        try(Scanner scanner = new Scanner(System.in);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)){

            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);



            String response = " ";

            while(!response.equals("Q")){
                System.out.println("P = Play");
                System.out.println("S = Stop");
                System.out.println("R = Reset");
                System.out.println("Q = Quit");

                System.out.print("Enter your choices: ");

                response = scanner.next().toUpperCase();

                switch (response){
                    case "P" -> clip.start();
                    case "S" -> clip.stop();
                    case "R" -> clip.setMicrosecondPosition(0);
                    case "Q" -> clip.close();
                    default -> System.out.println("Invalid choices");
                }
            }



        }catch (FileNotFoundException e){
            System.out.println("File not found");

        } catch (LineUnavailableException e){

            System.out.println("Cannot Access Audio File! ");

        }catch(UnsupportedAudioFileException e){
            System.out.println("Unsupported format! ");

        }catch (IOException e){

            System.out.println("Something went wrong! ");

        }finally {
            System.out.println("Bye!");
        }


    }
}
