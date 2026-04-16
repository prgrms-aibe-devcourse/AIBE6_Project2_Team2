package domain;

import com.Bgm;


public class SystemController {
    private final Service hs;
    public SystemController(Service service) {
        hs = service;
    }

    public void mainUi() {
        Bgm bgm = hs.getBgm();
        System.out.printf("""
                    %s님의 홈피
                    ♪ 현재 BGM: %s - %s
                    """.formatted(hs.getUser(), bgm.getArtist(), bgm.getTitle()));

        System.out.println("""
                    [1] 게시글 목록:   1
                    [2] 게시글 작성:   2
                    [3] BGM설정:       3
                    [4] 닉네임 변경:   4
                    [5] 따이월드 종료: 5
                    """);
    }

    public void end() {
        System.out.println("프로그램을 종료합니다.");
    }
}
