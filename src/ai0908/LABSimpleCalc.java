package ai0908;

import java.util.Scanner;

public class LABSimpleCalc {
    public static int calc(int n1, int n2, String operator){
        int result = 0;
        switch (operator){
           case "+": result = n1 + n2;
           break;
           case "-": result = n1 - n2;
           break;
           case "*": result = n1 * n2;
           break;
           case "/": result = n1 / n2;
           break;
            case "end":
                break;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in); //정수 입력 받을 때
        Scanner sc = new Scanner(System.in); //연산자 기호를 문자열로 입력받을 때

        System.out.println("******* 4칙 연산 계산기 *******");

        while(true) {
            System.out.print("1. 정수입력: ");
            int n1 = s.nextInt();

            System.out.print("2. 정수입력: ");
            int n2 = s.nextInt();

            System.out.print("3. 연산자입력(+, -, *, /, end): ");
            System.out.println("프로그램 종료를 원하면 end를 입력하세요.");
            String operator = sc.nextLine();
            if(operator.equals("end")){
                System.out.println("프로그램이 종료됩니다.");
                s.close();
                sc.close();
                return;
            }

            int result = calc(n1, n2, operator);

            System.out.printf("%d %s %d = %d\n", n1, operator, n2, result);
        }
    }
}
