import java.util.Scanner;

public class QuizGame {
    public static void main(String[] agrs) {
        Scanner sc = new Scanner(System.in);
        int rightAnswers =0;
        int wrongAnswers = 0;
        String[] questions = {
                "1. Which keyword is used to create an object?",
                "2. Which data type stores true or false?" };
        String[][] options = {
    {"A. class", "B. new", "C. static", "D. void"},
    {"A. int", "B. String", "C. boolean", "D. double"}
};
        char [] answers = {'B' , 'C'};
            for (int i = 0 ; i < questions.length ; i++ ){
                System.out.println(questions[i]);
                System.out.println();

                    for (String optionValue : options[i]){
                    System.out.println(optionValue);
                System.out.println();                
                }
                char answer = sc.next().toUpperCase().charAt(0);
                if(answer == answers[i]){
                    System.out.println("CORRECT!");
                    rightAnswers++;
                } else {
                    System.out.println("WRONG!");
                   // wrongAnswers++;
                }
                    
            }
            System.out.println("YOU GOT " + rightAnswers + " OUT OF " + questions.length +  " CORRECT!");
           // System.out.println(wrongAnswers);
           double percentageCorrect = (rightAnswers*100.0) / questions.length;
           System.out.println(percentageCorrect + "% ANSWERS ARE CORRECT");
           sc.close();
    }
}
