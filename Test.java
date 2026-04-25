package Program;

public class Test {
    void evaluate(int aptitude,int technical,int gradeSheet,int interview){
        int totalScore = aptitude + technical + gradeSheet + interview;
        if (totalScore>=80){
            System.out.println("candidate is selected for post of programmer");
        }else{
            System.out.println("candidate is not selected for post of programmer");
        }
    }

    void evaluate ( int interview){
        if (interview>=80){
            System.out.println("candidate is selected for post of project manager");
        }else{
            System.out.println("candidate is not selected for post of project manager");
        }
    }

    void evaluate ( int technical , int interview){
        int totalScore=technical+interview;
        if ( totalScore>=85){
            System.out.println("candidate is selected for post of team leader");
        }else{
            System.out.println("candidate is not selected for post of team leader");
        }
    }

    public static void main(String[]args){
        Test test=new Test();
        test.evaluate(20,30,15,20);
        test.evaluate(75);
        test.evaluate(40,45);
    }
}
