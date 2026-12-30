package ch08;

public class ForSumTest {
    public static void main(String[] args) {
        System.out.println("=== [문제 1] for 문으로 1~10 합계 구하기 ===");
        int i = 1;
        int sum = 0;

        for(i=1;i<=10;i++){
            sum += i;
        }

        System.out.println("1부터 10까지의 합: " + sum); // 55
    }
}
