package com;

import domain.HomepiController;
import domain.Service;
import domain.SystemController;
import global.Rq;

import java.util.Scanner;


public class App {

    private final Rq rq;
    private final SystemController systemController;
    private final HomepiController homepiController;
    private final Service service;

    public App() {
        rq = new Rq();
        service = new Service();
        systemController = new SystemController(service);
        homepiController = new HomepiController(service);
    }

    public void run() {
        Scanner sc = new Scanner(System.in);


        System.out.println("""
                ========================================
                        🌐 따이월드 (DDaiWorld)
                ========================================""");
        while (true) {

            systemController.mainUi();

            int cmd = rq.promptInt("선택(번호로 입력!) >> ");

            switch (cmd) {
                case 1 -> {
                    // 라벨?? 안쪽 while에 innerLoop 이라는 이름을 붙여서 안쪽 반복문만 제어
                    innerLoop:
                    while (true) {
                        homepiController.postRead();
                        int innerCmd = rq.promptInt("""
                                [1] 메인으로 돌아가기: 1
                                [2] 좋아요:            2
                                [3] 게시글 수정:       3
                                [4] 게시글 삭제:       4
                                [5] 새로운 글 등록     5
                                """);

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
                            case 5 -> {homepiController.postCreate();}
                            default -> {System.out.println("해당 번호에 메뉴가 없습니다.\n");}
                        }
                    }
                }
                case 2 -> homepiController.postCreate();

                case 3 -> {
                    //BGM 바꾸기
                    homepiController.changeBgm();
                }

                case 4 -> {homepiController.changeScreenName();}

                case 5 -> {systemController.end();
                    return;
                }

                default -> {
                    System.out.println("해당 번호에 메뉴가 없습니다.\n");
                }
            }
        }
    }
}
