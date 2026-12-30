package ch08;

public class ForSalaryTest {
    public static void main(String[] args) {
        long sarlary = 1;


        for (int month = 1; month < 36; month++) {
            sarlary *= 2;
            System.out.println(month+"개월차 급여"+sarlary);
        }

        System.out.println("3년째의 급여: "+sarlary);
    }
}
