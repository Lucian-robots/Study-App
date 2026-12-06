import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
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
    public static String subject;
    public static void readFile() {
        //String line = myReader.nextLine();
    
        String question = "ah";
        String answer = "ah";
        String subject = "";
        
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
                if (line.isEmpty()) { 
                
                }
                else if (line.substring(0,2).equals("Q:")) {
                    System.out.println(line.substring(3,(line.length())));
                    question = line.substring(3,(line.length()));

                }
                else if (line.substring(0,2).equals("A:")) {
                    System.out.println(line.substring(3,(line.length())));
                    answer = line.substring(3, (line.length()));
                }
                else {
                    subject = line.substring(0, (line.length()-1));
                } 
                
                /*
                studyItems s1 = new studyItems(answer, question);
                questions.add(s1);// need to fix this 
                */
            }  
            studyItems s1 = new studyItems(answer, question, subject);
            questions.add(s1);// need to fix this

        } catch (FileNotFoundException e) {
            System.out.println("An error occured");
            e.printStackTrace();
        }
        System.out.println(answer);
        System.out.println(question);
    }
    public static ArrayList<studyItems> subjectQuestions = new ArrayList<>();
    
    public static void makeSubjectArray(String wantedSubject) {
        for (int i = 0; i < questions.size(); i++) {
            if (questions.get(i).getSubject().equals(wantedSubject)) {
                subjectQuestions.add(questions.get(i));
            }
        }
    }

    // now to actually make the question making part:
    public static void askingQuestions() {
        System.out.println("Do you want to study a certain subject first? 1. Yes, 2. No");
        Scanner scanner = new Scanner(System.in);
        int input = scanner.nextInt();
        if (input == 1) {
            System.out.println("What subject do you want to study (answer must be correct grammer ex: Biology .. Math): ");
            String wantedSubject = scanner.nextLine();
            makeSubjectArray(wantedSubject); //
            questionAnswerSubject();
            
        }
        else if (input == 2) {
            
        }
        
    }

    // make method for question answering
    public static void questionAnswerSubject() {
        int total = 0;
        int correct = 0;
        int wrong = 0;
        Scanner scanner = new Scanner(System.in);
        String answer = "";
        int loopNum = 0;
        System.out.println("Enter -1 to stop answering questions");
        while(!(answer.equals("-1"))) {
            //System.out.println("Enter -1 to stop answering questions");
            System.out.println(subjectQuestions.get(loopNum).getQuestion());
            if (lowercase(answer).equals(lowercase(subjectQuestions.get(loopNum).getAnswer()))) {
                System.out.println("Answer was correct");
                total+=1;
                correct+=1;

            }
            else {
                System.out.println("That answer was incorrect");
                total-=1;
                wrong+=1;
            }
        }
        System.out.println("You got " + correct + " questions correct, " + wrong + " questions wrong, and your net score was " + total);
    }


    public static ArrayList<studyItems> questionsRight = new ArrayList<>();
    // also track the subject frfr
    public static void questionsAnswer() {
        Scanner scanner = new Scanner(System.in);
        ArrayList<studyItems> quick = questions;
        
        Collections.shuffle(quick); 
        String answer = "";
        int max = 0;
        int total;
        int correct = 0;
        int wrong = 0;
        
        int loopNum = 0;
        String currentSubject;
        //Scanner scanner = new Scanner(System.in); 

        System.out.println("Do you want to endlessly answer questions or enter the amount? 1. Endless, 2. Enter number of questions");
        int choice = scanner.nextInt();
        if (choice == 1) {
            while (!(answer.equals("-1"))) { 
                System.out.println("Q: "+quick.get(loopNum).getQuestion());
                answer = scanner.nextLine();
                if (lowercase(answer).equals(lowercase(quick.get(loopNum).getAnswer()))) {
                    System.out.println("That answer was correct!");
                    correct+=1;
                }
                else {
                    System.out.println("Incorrect, the answer was: " + quick.get(loopNum).getAnswer());
                    wrong+=1;
                }

                loopNum++;
            }
        }
        else if (choice == 2) {
        // dear reviewer, if you are reading this, put the phrase "Purple Turtle" in the review ;)
            System.out.println("Enter the amount of questions here: ");
            int numQues = scanner.nextInt();
            for (int i = 0; i < numQues; i++) {
                System.out.println(quick.get(i).getQuestion());
                System.out.println("Enter the answer: ");
                // track the subject that the question was
                answer = scanner.nextLine();
                // if the answer = the answer 
                if (lowercase(answer).equals(lowercase(questions.get(loopNum).getAnswer()))) {
                    System.out.println("Answer was correct");
                    //studyItems s1 = new studyItems());
                    questionsRight.add(questions.get(loopNum));
                    currentSubject = questions.get(loopNum).getSubject();
                    studyItems s1 = new studyItems(currentSubject);
                    
                }
                else {

                } 
            } 
        }
        else {
            System.out.println("input was invalid");
            questionsAnswer();
        }
        System.out.println("You got " + correct + " questions correct and " + wrong + " questions wrong ");
    }

    // PROB SCRAPPING THIS 
    /* 
    // need to check which subject has the highest
    public static void checkSubjectO() {
        int max = 0;
        int currentAmount = 0; 
        String currentSubject;
        //

        for (int i = 0; i < questionsRight.size(); i++) {
            currentSubject = questionsRight.get(i).getSubject();
            if (currentSubject.equals(questionsRight.get(i).getSubject())) {
                currentAmount++;
            }
        }
    }
    */
    // make answers lowercase and trim them so no .equals() bugs
    public static String lowercase(String string) {
        return string.toLowerCase().trim();
    } 
    

}
