package global;

import java.util.Scanner;

public class Rq {

    private final Scanner sc;

    public Rq() {
        this.sc = new Scanner(System.in);
    }

    public String prompt(String msg) {
        System.out.println(msg);
        return sc.nextLine();
    }


    public int promptInt(String msg) {
        while (true) {
            System.out.println(msg);
            String input = sc.nextLine();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("명령어를 숫자로 입력해주세요");
            }

        }
    }

}

