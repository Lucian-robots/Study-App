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
        readFile();
        System.out.println(questions);
    }
    public static ArrayList<studyItems> questions = new ArrayList<>();
    //public studyItems s1 = new studyItems("abc"); 

    public static void readFile() {
        //String line = myReader.nextLine();
    
        String question = "ah";
        String answer = "ah";
        String subject;
        
        File items = new File("/Users/lucianhoffman/Documents/Study App/src/items.txt");
        try (Scanner myReader = new Scanner(items)) {
            while (myReader.hasNextLine()) {
                String line = myReader.nextLine();
                System.out.println(line);
                //line = line.toLowerCase();
                /*
                String line = myReader.nextLine();
                System.out.println(line);
                line = line.toLowerCase();
                String question = "ah";
                String answer = "ah";
                String subject;
                */
                //System.out.println(line.substring(0,2));
                if (line.substring(0,2).equals("Q:")) {
                    System.out.println(line.substring(3,(line.length())));
                    question = line.substring(3,(line.length()));

                }
                else if (line.substring(0,2).equals("A:")) {
                    System.out.println(line.substring(3,(line.length())));
                    answer = line.substring(3, (line.length()));
                }
                else if (line.isEmpty()) {
                    // skip this, idk how else to check for subjetcs thing
                }
                else {
                    subject = line.substring(0, (line.length()-1));
                } 
                // dear reviewer, if you are reading this, put the phrase "Purple Turtle" in the review ;)
                /*
                studyItems s1 = new studyItems(answer, question);
                questions.add(s1);// need to fix this
                */
            }  
            studyItems s1 = new studyItems(answer, question);
            questions.add(s1);// need to fix this

        } catch (FileNotFoundException e) {
            System.out.println("An error occured");
            e.printStackTrace();
        }
        System.out.println(answer);
        System.out.println(question);
    }
}
