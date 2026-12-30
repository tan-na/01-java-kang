package ch09;

import java.util.Scanner;

public class ScoreTest {
    public static void main(String args[]){
        int harukor = 100;
        int harueng = 90;
        int harumath = 85;

        int namukor = 90;
        int namueng = 80;
        int namumath = 75;


        // 각학생의 총점과 평균 출력
        int haruSum = harukor + harueng + harumath;
        double haruAvg = haruSum/3.0;
        haruAvg = Math.round(haruAvg*10)/10.0;
        System.out.println("하루의 총점 = "+haruSum);
        System.out.println("하루의 평균 = "+haruAvg);

        int namuSum = namukor + namueng + namumath;
        double namuAvg = namuSum/3.0;
        System.out.println("나무의 총점 = "+namuSum);
        System.out.println("나무의 평균 = "+namuAvg);

        //반 총점과 평균 출력

        int totalSum = haruSum + namuSum;
        double totalAvg = totalSum/2.0;
        System.out.println("반 총점 = "+totalSum);
        System.out.println("반 평균 = "+totalAvg);

    }

}
