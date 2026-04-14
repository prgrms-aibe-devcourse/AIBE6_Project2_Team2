package com;

import java.util.Scanner;

public class App {
    public void run() {
        Scanner sc = new Scanner(System.in);
        System.out.println("""
                ========================================
                        🌐 따이월드 (DDaiWorld)
                ========================================""");
        while (true) {
            System.out.printf("""
                    %s님의 홈피
                    ♪ 현재 BGM:: %s
                    
                    ""","사랑", "프리스타일 - Y");

            System.out.println("""
                    [1]게시글 목록: 1
                    [2]게시글 작성: 2
                    [3]BGM설정:     3
                    """);
            System.out.print("선택(번호로 입력!) >>");
            int cmd = sc.nextInt();
            sc.nextLine();


            switch(cmd) {
                case 1 -> {

                }
                case 2 -> {
                }
                case 3 -> {

                }
            }






            System.out.println("-----내 홈피 게시글----");

            break;
        }
    }
}
