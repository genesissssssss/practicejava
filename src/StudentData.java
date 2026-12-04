import java.util.Scanner;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
public class StudentData {

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Enter age: ");
        int age = input.nextInt();
        input.nextLine();

        System.out.print("Enter course: ");
        String course = input.nextLine();


        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("C:\\Users\\Admin\\OneDrive\\Desktop\\Student Information.txt"))){

            writer.write("Student Information");
            writer.newLine();
            writer.write("Name: " + name);
            writer.newLine();
            writer.write("Age: " + age);
            writer.newLine();
            writer.write("Course: " + course);
            writer.newLine();

            System.out.println("\nStudent information saved successfully!");


        }catch (IOException e){
            System.out.println("Something went wrong! " + e.getMessage());
        }

        input.close();

    }
}
