package ch07;

public class SwitchSolove {
    public static void main(String[] args) {
        //ADMIN일 경우 "관리자 권한" 출력
        //USER일 경우 "일반 사용자" 출력
        //둘다 아닐 경우 "권한 없음" 출력
        String role = "ADMIN";

        switch (role) {
            case "ADMIN":
                System.out.println("관리자 권한");
                break;
            case "USER":
                System.out.println("일반 사용자");
                break;
            default:
                System.out.println("권한 없음");
        }

        // Switch Expression 구현
        switch (role) {
            case "ADMIN" -> System.out.println("관리자 권한");
            case "USER" -> System.out.println("일반 사용자");
            default -> System.out.println("권한 없음");
        }

        //SUN, SAT 경우 "주말" 출력
        //MON, TUE, WED, THU ,FRI "평일"출력
        //그 밖의 경우 "알 수 없음" 출력
        String day = "SUN";

        switch (day) {
            case "SUN":
            case "SAT":
                System.out.println("주말");
                break;
            case "MON":
            case "TUE":
            case "WED":
            case "THU":
            case "FRI":
                System.out.println("평일");
                break;
            default:
                System.out.println("알 수 없음");
        }

        // Switch Expression 구현

        day = switch (day) {
            case "SUN", "SAT" -> "주말";

            case "MON", "TUE", "WED", "THU", "FRI" -> "평일";

            default -> "알 수 없음";
        };

        System.out.println(day);

        //1이면"하나"
        //2이면"둘"
        //나머지는 "기타" 출력
        int number = 2;
        String result = "";

        switch (number) {
            case 1:
                result = "하나";
                break;
            case 2:
                result = "둘";
                break;
            default:
                result = "기타";
        }

        System.out.println(result);

        // Switch Expression 구현

        result = switch (number) {
            case 1 -> "하나";
            case 2 -> "둘";
            default -> "기타";
        };

        System.out.println(result);
    }
}

