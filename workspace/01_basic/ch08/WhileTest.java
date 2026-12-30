package ch08;

public class WhileTest {
    public static void main(String[] args) {
        int i = 1;
        int num = 5;
        int sum = 0;

        //반복문 없이
//        sum += i;
//        sum += num;
//        System.out.println("i: "+i+", sum: "+sum);
//        i++;
//        sum = sum + i;
//        System.out.println("i: "+i+", sum: "+sum);
//
//        sum+=i;
//        System.out.println("i: "+i+", sum: "+sum);

        while (i < num) {
            sum += i;
            System.out.println("i: "+i+", sum: "+sum);
            i++;
        }

        System.out.println("1부터"+num+"까지의 합계: "+sum);
    }
}
