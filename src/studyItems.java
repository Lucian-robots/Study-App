public class studyItems {
    public String question;
    public String answer;
    public String subject;

    public studyItems(String tempAnswer, String tempQuestion, String tempSubject) {
        this.question = tempQuestion;
        this.answer = tempAnswer;
        this.subject = tempSubject;
    }
    public String getQuestion() {
        return question;
    }
    public String getAnswer() {
        return answer;
    }
    public String getSubject() {
        return subject;
    }
    @Override
    public String toString() {
        return question + " " + answer + " " + subject;
    }
}
