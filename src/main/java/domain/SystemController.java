package domain;

public class SystemController {
    public void mainUi() {
        System.out.printf("""
                    %s님의 홈피
                    ♪ 현재 BGM:: %s
                    
                    """, "연수맨", "프리스타일 - Y");

        System.out.println("""
                    [1] 게시글 목록:   1
                    [2] 게시글 작성:   2
                    [3] BGM설정:       3
                    [4] 따이월드 종료: 4
                    """);
    }

    public void end() {
        System.out.println("프로그램을 종료합니다.");
    }
}
