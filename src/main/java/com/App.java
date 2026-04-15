package com;

import domain.HomepiController;
import domain.SystemController;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class App {

    private final SystemController systemController;
    private final HomepiController homepiController;

    public App() {
        systemController = new SystemController();
        homepiController = new HomepiController();
    }

    public void run() {
        Scanner sc = new Scanner(System.in);

        System.out.println("""
                ========================================
                        🌐 따이월드 (DDaiWorld)
                ========================================""");
        while (true) {

            systemController.mainUi();

            System.out.print("선택(번호로 입력!) >> ");
            int cmd = sc.nextInt();
            sc.nextLine();

            switch (cmd) {
                case 1 -> {
                    homepiController.postRead();

                    // 라벨?? 안쪽 while에 innerLoop 이라는 이름을 붙여서 안쪽 반복문만 제어
                    innerLoop:
                    while (true) {
                        System.out.println("""
                                [1] 메인으로 돌아가기: 1
                                [2] 좋아요:            2
                                [3] 게시글 수정:       3
                                [4] 게시글 삭제:       4
                                """);
                        String input = sc.nextLine();
                        int innerCmd;
                        try {
                            innerCmd = Integer.parseInt(input);
                        } catch(NumberFormatException e) {
                            System.out.println("명령어를 숫자로 입력해주세요");
                            return;
                        }
                        switch (innerCmd) {
                            case 1 -> {
                                System.out.println("메인으로 돌아갑니다.");
                                //여기서 제어
                                break innerLoop;
                            }
                            case 2 -> {
                                homepiController.likedPost();
                            }

                            case 3 -> {
                                homepiController.postModify();
                            }

                            case 4 -> {
                                homepiController.postDelete();
                            }
                        }
                    }
                }
                case 2 -> homepiController.postCreate();

                case 3 -> {

                }

                case 4 -> {systemController.end();
                    return;
                }
                default -> {
                    System.out.println("번호에 해당하는 메뉴가 없습니다.");
                }
            }
        }
    }
}
