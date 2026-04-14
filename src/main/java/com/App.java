package com;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public void run() {
        Scanner sc = new Scanner(System.in);
        List<Post> postList = new ArrayList<>();
        int id = 0;
        System.out.println("""
                ========================================
                        🌐 따이월드 (DDaiWorld)
                ========================================""");
        while (true) {
            System.out.printf("""
                    %s님의 홈피
                    ♪ 현재 BGM:: %s
                    
                    ""","연수맨", "프리스타일 - Y");

            System.out.println("""
                    [1] 게시글 목록:   1
                    [2] 게시글 작성:   2
                    [3] BGM설정:       3
                    [4] 따이월드 종료: 4
                    """);
            System.out.print("선택(번호로 입력!) >> ");
            int cmd = sc.nextInt();
            sc.nextLine();


            switch(cmd) {
                case 1 -> {
                    System.out.println("-----내 홈피 게시글----\n");
                    if(postList.isEmpty()) {
                        System.out.println("아직은 게시물이 없어요!\n");
                        break;
                    }
                    System.out.println("| 아이디 | 제목 | 내용 |  ");
                    System.out.println("===========================\n");
                    for(Post p : postList) {
                        System.out.println("%d | %s | %s\n".formatted(p.id, p.title, p.content));
                        System.out.println("좋아요: %d".formatted(p.likes));
                        System.out.println("------------------------------");
                    }

                    // 라벨?? 안쪽 while에 innerLoop 이라는 이름을 붙여서 안쪽 반복문만 제어
                    innerLoop:
                    while(true) {
                        System.out.println("""
                                [1] 메인으로 돌아가기: 1
                                [2] 좋아요:            2
                                [3] 게시글 수정:       3
                                [4] 게시글 삭제:       4
                                """);
                        int innerCmd = sc.nextInt();
                        sc.nextLine();
                        switch(innerCmd) {
                            case 1 -> {
                                System.out.println("메인으로 돌아갑니다.");
                                //여기서 제어
                                break innerLoop;
                                }
                            case 2 -> {}
                            case 3 -> {}
                            case 4 -> {}
                        }
                    }

                }
                case 2 -> {
                    System.out.print("게시글의 제목을 입력해주세요: ");
                    String title = sc.nextLine();
                    System.out.print("게시글의 내용을 입력해주세요: ");
                    String content = sc.nextLine();

                    postList.add(new Post(++id, title,content));

                }
                case 3 -> {

                }

                case 4 -> {
                    System.out.println("프로그램을 종료합니다.");
                    return;
                }

            }
        }
    }
}
