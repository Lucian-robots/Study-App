public class studyItems {
    public String question;
    public String answer;

    public studyItems(String tempAnswer, String tempQuestion) {
        this.question = tempQuestion;
        this.answer = tempAnswer;
    }
    public String getQuestion() {
        return question;
    }
    public String getAnswer() {
        return answer;
    }
    
    
    public String toString() {
        return question + " " + answer;
    }
}
