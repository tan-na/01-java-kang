package ch07;

public class SwitchDiscountTest {
    public static void main(String[] args) {
        int price = 10000;
        char grade = 'C';
        int discountRate = 0;
        int lastPrice = price;

        //if문
        if (grade == 'A') {
            discountRate = 50;
        }else if (grade == 'B') {
            discountRate = 30;
        }else if (grade == 'C') {
            discountRate = 10;
        }

        lastPrice = (int)(price * (1-discountRate/100.0));

        System.out.printf("회원님은 %s등급이므로 정상가 %d원에서 %d% 할인된 가격 %d원 입니다.",grade,price,discountRate,lastPrice);
    }
}
