import java.util.*;
public class QuestionService {

    //array of references to Question objects
    Question questions[] = new Question[5];
    String Selection[]=new String[5];


    public QuestionService() {

        questions[0] = new Question(1,"who is pawala?","ntr","pk","rc","AA","b");
        questions[1] = new Question(1,"who is nakka?","ntr","pk","rc","AA","d");
        questions[2] = new Question(1,"who is cheddy?","ntr","pk","rc","AA","c");
        questions[3] = new Question(1,"who is barre?","pb","pk","rc","AA","a");
        questions[4] = new Question(1,"who is konda?","vd","pk","rc","AA","a");


    }
        
    public void playQuiz(){

        int i=0;

        for(Question q : questions){
            System.out.println("Question no: "+q.getId());
            System.out.println(q.getQuestion());
            System.out.println("a. "+q.getOpt1());
            System.out.println("b. "+q.getOpt2());
            System.out.println("c. "+q.getOpt3());
            System.out.println("d. "+q.getOpt4());

            Scanner sc = new Scanner(System.in);
            Selection[i] = sc.nextLine();
            i++;

        }

        System.out.println("Your answers are: ");
        for(String s: Selection){
            System.out.println(s);
        }

        //sc.close();
            
    }

    public void printScore() {
        int score = 0;
        for(int i=0; i<questions.length; i++) {

            Question q = questions[i];
            String actualAnswer = q.getAnswer();
            String userAnswer = Selection[i];

            if(actualAnswer.equals(userAnswer)){
                score++;
            }
        }
        System.out.println("Your score is: " + score + "/" + questions.length);

    }

}