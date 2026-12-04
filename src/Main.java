import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;


public class Main {
   
    public static int correct;
    public static int wrong;
    public static ArrayList<studyItems> questionsNum = new ArrayList<>();
    // don't mind this
    public static Scanner whyIsScannerDisapperaingWhenIClickCMDSSoNowIHaveToMakeThisSoItDoesntDisapear = new Scanner(System.in);

    public static void main(String[]args) {
        System.out.println("Welome to the study app! Create a .txt and put it in the src folder of this project. Format is: \nQ: question here\nA: answer here");

    }
    public ArrayList<studyItems> questions = new ArrayList<>();

    public static void readFile() {
       
       
        File items = new File("/Users/lucianhoffman/Documents/Study App/items.txt");
        try (Scanner myReader = new Scanner(items)) {
            while (myReader.hasNextLine()) {
                String line = myReader.nextLine();
                line = line.toLowerCase();
                String question;
                String subject;
                if (line.substring(0,2).equals("q.") || line.substring(0,2).equals("a.")) {
                    question = line.substring(3,(line.length()-1));

                }
                else if (line.isEmpty()) {
                    // skip this, idk how else to check for subjetcs thing
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("An error occured");
            e.printStackTrace();
        }

    }
}
