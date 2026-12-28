package ch05;

import java.util.Scanner;

public class ScannerTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("이름 입력:");
        String name = sc.nextLine();

        System.out.println("나이 입력:");
        int age = sc.nextInt();

        System.out.println("키 입력:");
        double height = sc.nextDouble();

        System.out.printf("입력 결과 - 이름: %s, 나이: %d, 키: %.1f", name, age, height);

        sc.close();
    }
}
