import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;

public class StudentFileReader {
    public static void main(String[] args){

        String filePath = "C:\\\\Users\\\\Admin\\\\OneDrive\\\\Desktop\\\\Student Information.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))){

            String line;
            while ((line = reader.readLine()) != null){
                System.out.println(line);
            }
        }catch (FileNotFoundException e){
            System.out.println("File Cannot Found! ");
        }catch (IOException e){
            System.out.println("Something went wrong! " + e.getMessage());
        }

    }
}
