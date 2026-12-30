package ch08;

public class WhileSalaryQuiz {
    public static void main(String[] args) {
        int month = 1;
        int salary = 1;

        while (salary < 1_0000_0000) {
            salary *= 2;
            month++;
        }
        System.out.println(month + "달의 월급: " + salary);
    }
}
