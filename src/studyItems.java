public class studyItems {
    public String question;
    public String answer;
    public String subject;
    public int times;
    public String subjectTimes;

    public studyItems(String tempAnswer, String tempQuestion, String tempSubject) {
        this.question = tempQuestion;
        this.answer = tempAnswer;
        this.subject = tempSubject;
    }
    // using this just for 1 method in the questionAnswer 
    public studyItems(String subject, int occurences) {
        this.subjectTimes = subject;
        this.times = occurences;
    }
    public studyItems(String tempSubject) {
        subjectTimes = tempSubject;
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
    public int getTimes() {
        return times;
    }
    public String getSubjectSims() {
        return subjectTimes;
    }

    @Override
    public String toString() {
        if (times <= 0) {    
            return "Q: "+ question + " A: " + answer + " Subject:" + subject;
        }
        else {
            return times + subjectTimes;
        }
    }
}
