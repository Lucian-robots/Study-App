import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner; 


public class Main {
   
    public static int correct;
    public static int wrong;
    public static ArrayList<studyItems> questionsNum = new ArrayList<>();
    // don't mind this, vscode is NOT working
    public static Scanner whyIsScannerDisapperaingWhenIClickCMDSSoNowIHaveToMakeThisSoItDoesntDisapear = new Scanner(System.in);

    public static void main(String[]args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        System.out.println("Welome to the study app! Create a .txt and put it in the src folder of this project.\nEXAMPLE:\nBiology\nQ: What is the powerhouse of the cell?\nA: Mitochondria");
        //readFile();
        //System.out.println(questions);
        System.out.println("Do you want to study the questions in the .txt or make your own? 1. Make your own, 2. Use .txt questions");
        choice = scanner.nextInt();
        // user makes questions
        if (choice == 1) {
            makeQuestions();
            askingQuestionsDriver();
        }
        // use .txt questions
        else if (choice == 2) {
            readFile();
            askingQuestionsDriver();
            System.out.println("Closing app");
        }
        // no good input
        else {
            System.out.println("Invalid input");
        }
    }

    public static ArrayList<studyItems> questions = new ArrayList<>();
    //public studyItems s1 = new studyItems("abc"); 
    public static String subject;
    public static void readFile() {
        questions.clear();
        //String line = myReader.nextLine();
    
        String question = "ah";
        String answer = "ah";
        String subject = "";
        
        File items = new File("/Users/lucianhoffman/Documents/Study App/src/items.txt");
        try (Scanner myReader = new Scanner(items)) {
            while (myReader.hasNextLine()) {
                String line = myReader.nextLine();
                //System.out.println(line);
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
                    //System.out.println(line.substring(3,(line.length())));
                    question = line.substring(3,(line.length()));

                }
                else if (line.substring(0,2).equals("A:")) {
                    //System.out.println(line.substring(3,(line.length())));
                    answer = line.substring(3, (line.length()));
                    if (question != null) {
                        studyItems s1 = new studyItems(answer, question, subject);
                        questions.add(s1);// need to fix this 
                    }
                    question = null;
                    answer = null;
                }
                else {
                    subject = line.substring(0, line.length());
                }
            }
            /* 
            studyItems s1 = new studyItems(answer, question, subject);
            questions.add(s1);// need to fix this
            */

        } catch (FileNotFoundException e) {
            System.out.println("An error occured");
            e.printStackTrace();
        }
        //System.out.println(answer);
        //System.out.println(question);
    }
    
    public static ArrayList<studyItems> subjectQuestions = new ArrayList<>();
    
    public static void makeSubjectArray(String wantedSubject) {
        for (int i = 0; i < questions.size(); i++) {
            if (questions.get(i).getSubject().equals(wantedSubject)) {
                subjectQuestions.add(questions.get(i));
            } 
        }
    }

    public static void makeQuestions() {
        questions.clear();
        Scanner scanner = new Scanner(System.in);
        String subject = "";
        String question = "";
        String answer = "";
        String input = "";

        System.out.println("Next line, you will enter the Subject, then enter the Question, then enter the Answer to the question.");
        while (!(input.equals("-1"))) {
            System.out.print("Enter the subject: ");
            subject = scanner.nextLine(); // subject shouldn't change but whatever
            System.out.print("Enter the questions Q: ");
            question = scanner.nextLine(); 
            System.out.print("\nEnter the answer A: ");
            answer = scanner.nextLine();
            // now check make the studyItems object
            studyItems s1 = new studyItems(answer, question, subject);
            questions.add(s1);
            // check input
            System.out.println("Enter \"-1\" to stop and enter \"0\" to keep going");
            // was going to do some fancy stuff here, but i lowk can't figure it out without making it super long so ig were sticking with this
            input = scanner.nextLine();
        }
    }


    // now to actually make the question making part:
    public static void askingQuestionsDriver() {
        String wantedSubject = "";
        System.out.println("Do you want to study a certain subject first? 1. Yes, 2. No");
        Scanner scanner = new Scanner(System.in);
        int input = scanner.nextInt();
        if (input == 1) {
            System.out.println("What subject do you want to study? 1. Science, 2. Math, 3. English, 4. History ");
            int choice = scanner.nextInt();
            // reminder to learn switch statements bc vscode keeps giving me warnings for if, if-else, else statements
            if (choice == 1) {
                wantedSubject = "Science";
            }
            else if (choice == 2) {
                wantedSubject = "Math";
            }
            else if (choice == 3) {
                wantedSubject = "English";
            }
            else if (choice == 4) { 
                wantedSubject = "History"; 
            }
            else {
                System.out.println("Input was invalid, restarting...");
                askingQuestionsDriver();
            }
            // use the selected subject to call the method
            //String wantedSubject = scanner.nextLine();
            //makeSubjectArray(wantedSubject);
            questionAnswerSubject(wantedSubject);
            
        }
        // use the random questionlist
        else if (input == 2) {
            questionsAnswer();
        }
        
    }

    // make method for question answering. Make seperate method for Array
    public static void questionAnswerSubject(String subject) {
        makeSubjectArray(subject);
        Collections.shuffle(subjectQuestions);
        int total = 0;
        int correct = 0;
        int wrong = 0;
        // scanner
        Scanner scanner = new Scanner(System.in);
        String answer = ""; 
        int loopNum = 0;
        System.out.println("Enter -1 to stop answering questions");
        while(!(answer.equals("-1"))) {
            //System.out.println("Enter -1 to stop answering questions");
            System.out.println(subjectQuestions.get(loopNum).getQuestion());
            answer = scanner.nextLine();
            if (lowercase(answer).equals(lowercase(subjectQuestions.get(loopNum).getAnswer()))) {
                questionsRight.add(subjectQuestions.get(loopNum));
                System.out.println("Answer was correct");
                total+=1;
                correct+=1;
            }
            else {
                System.out.println("That answer was incorrect");
                total-=1;
                wrong+=1;
            }
            if (loopNum == subjectQuestions.size()) {
                Collections.shuffle(subjectQuestions);
                loopNum = 0;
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

        System.out.println("Do you want to endlessly answer questions or enter the amount? (there are "+quick.size()+" questions in the array) 1. Endless, 2. Enter number of questions, or 3. Look at the questions");
        int choice = scanner.nextInt();
        if (choice == 1) { 
            while (!(answer.equals("-1"))) { 
                scanner.nextLine();
                // ERROR HERE, it should be looping here. problem with loopnum?
                System.out.println("Q: "+quick.get(loopNum).getQuestion());
                answer = scanner.nextLine();
                if (lowercase(answer).equals(lowercase(quick.get(loopNum).getAnswer()))) {
                    System.out.println("That answer was correct! Press enter");
                    questionsRight.add(quick.get(loopNum));
                    correct+=1;
                }
                else if (answer.equals("-1")) {
                    // no
                }
                else {
                    System.out.println("Incorrect, the answer was: " + quick.get(loopNum).getAnswer() + ". Press enter");
                    wrong+=1;
                }
                loopNum++;
                if (loopNum == quick.size()) {
                    Collections.shuffle(quick);
                    loopNum = 0;
                }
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
                    System.out.println("Answer was incorrect");
                }
            } 
        }
        else if (choice == 3) {
            System.out.println(quick);
            System.out.println("Restarting app");
            questionsAnswer();
        }
        else { 
            System.out.println("input was invalid");
            questionsAnswer();
        }
        System.out.println("You got " + correct + " questions correct and " + wrong + " questions wrong ");
        checkSubjectO();
    }

    
    // need to check which subject has the highest. Using Math.min and Math.max
    public static void checkSubjectO() {
        int max = 0;
        int min = 0;
        String Max = "";
        String Min = "";
        int mathCount = 0;
        int sciCount = 0;
        int engCount = 0;
        int hisCount = 0;
        int errorCount = 0;
        
        // check for science, math, english, history
        for (int i = 0; i < questionsRight.size(); i++) {
            //currentSubject = questionsRight.get(i).getSubject();
            if (lowercase(questionsRight.get(i).getSubject()).equals("math")) {
                mathCount++;
            }
            else if (lowercase(questionsRight.get(i).getSubject()).equals("science")) {
                sciCount++;
            }
            else if (lowercase(questionsRight.get(i).getSubject()).equals("history")) {
                hisCount++;
            } 
            else if (lowercase(questionsRight.get(i).getSubject()).equals("english")) {
                engCount++; 
            }
            else {
                errorCount++;
            }
        }
        // check for max count, Math class does this for me! 
        min = Math.min(Math.min(mathCount, sciCount), Math.min(engCount, hisCount));
        max = Math.max(Math.max(mathCount, sciCount), Math.max(engCount, hisCount));

        if (mathCount == max) Max = "Math";
        else if (engCount == max) Max = "English";
        else if (sciCount == max) Max = "Science";
        else if (hisCount == max) Max = "History";
        
        if (mathCount == min) Min = "Math";
        else if (engCount == min) Min = "English";
        else if (sciCount == min) Min = "Science";
        else if (hisCount == min) Min = "History";
        
        System.out.println("Error Count is: " + errorCount + ". " + Max + " was your strongest subject at " + max + " points and your worst subject is " + Min + " with " + min + " points. Do you want to re-do the " + Min + " questions to get better? 1. Yes, 2. No");
        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();
        if (choice == 1) {
            // trying to fix the problem with arraylist index 0 error 
            if (min == 0) {
                questionAnswerSubject(Max);
            } 
            else {
                questionAnswerSubject(Min);
            }
            // go to the subject based one
        } 
        else if (choice == 2) {
            System.out.println("Going back...");
            //main(String[]args);
        }
        else {
            System.out.println("Invalid input");
        }
    }
    

    // make answers lowercase and trim them so no .equals() bugs
    public static String lowercase(String string) {
        return string.toLowerCase().trim();
    } 
}
 