package domain;

import com.Post;
import global.Rq;

import java.time.format.DateTimeFormatter;
import java.util.List;


public class HomepiController {
    private final Service service;
    private final Rq rq;

    public HomepiController(Service service) {
        this.service = service;
        rq = new Rq();
    }

    // Read 메서드
    public void postRead() {

        List<Post> postList = service.findAll();
        System.out.println("-----내 홈피 게시글----\n");
        if (postList.isEmpty()) {
            System.out.println("[아직은 게시물이 없어요!]\n");
            return;
        }
        System.out.println("| 아이디 | 제목 | 내용 |  ");
        System.out.println("===========================\n");
        for (Post p : postList) {
            System.out.println("%d | %s | %s\n".formatted(p.getId(), p.getTitle(), p.getContent()));
            System.out.println("좋아요: %d".formatted(p.getLikes()));
            System.out.println("작성시간: %s".formatted(p.getWriteAt().format(DateTimeFormatter.ofPattern("yyyy-MM-dd/HH:mm"))));
            System.out.println("------------------------------\n");
        }
    }

    // Create 메서드
    public void postCreate() {
        String title = rq.prompt("게시글의 제목을 입력해주세요: ");
        String content = rq.prompt("게시글의 내용을 입력해주세요: ");
        service.addPost(title, content);
    }

    // Update 메서드

    public void postModify() {
        while (true) {
            List<Post> postList = service.findAll();

            if (postList.isEmpty()) {
                System.out.println("수정할 게시글이 없습니다.");
                return;
            }

            System.out.println("어떤글을 수정 할까요?");
            for (Post p : postList) {
                System.out.println("%d: %s".formatted(p.getId(), p.getTitle()));
            }
            int choiceId = rq.promptInt("수정할 글의 아이디를 입력해주세요: [취소: 0]");

            if(choiceId == 0) {
                break;
            }

            Post p = service.findById(choiceId);

            if (p == null) {
                System.out.println("[해당 아이디의 게시글이 없습니다]\n");
                continue;
            }

            System.out.println("현재 제목: %s".formatted(p.getTitle()));
            String newTitle = rq.prompt("새로운 제목을 입력해주세요: ");

            System.out.println("현재 내용: %s".formatted(p.getContent()));
            String newContent = rq.prompt("새로운 내용을 입력해주세요: ");

            boolean check = service.updatePost(p, newTitle, newContent);

            if (check) {
                System.out.println("[%d번 게시물을 성공적으로 수정하였습니다!]\n".formatted(p.getId()));
                return;
            }
            System.out.println("문제가 발생했습니다 다시 시도해주세요\n.".formatted(choiceId));

        }

    }

    // Delete 메서드

    public void postDelete() {
         while(true) {
            List<Post> postList = service.findAll();

            if (postList.isEmpty()) {
                System.out.println("[해당 게시글이 없습니다]");
                return;
            }

            System.out.println("어떤글을 삭제 할까요?");
            for (Post p : postList) {
                System.out.println("%d: %s".formatted(p.getId(), p.getTitle()));
            }

            int choiceId = rq.promptInt("삭제할 글의 아이디를 입력해주세요: [취소: 0]");
             if(choiceId == 0) {
                 break;
             }
            Post deletePost = service.findById(choiceId);

            if (deletePost == null) {
                System.out.println("[해당 아이디의 게시물을 찾을 수 없습니다]\n");
                continue;
            }

            boolean check = service.deletePost(deletePost);

            if(check) {
                System.out.println("[" + choiceId + "번 게시글을 성공적으로 삭제했습니다!]\n");
                return;
            }

        }
    }

    public void likedPost() {
        while(true) {
            List<Post> postList = service.findAll();
            if(postList.isEmpty()) {
                System.out.println("[해당 게시글이 없습니다]");
                return;
            }
            System.out.println("어떤글에 좋아요를 누를까요?");
            for (Post p : postList) {
                System.out.println("%d: %s".formatted(p.getId(), p.getTitle()));
            }

            int choiceId = rq.promptInt("좋아요 할 글에 아이디를 입력해주세요: [취소: 0]");
            if(choiceId == 0) {
                return;
            }
            Post like = service.findById(choiceId);
            boolean check = service.likePost(like);

            if(check) {
                System.out.println("[" + choiceId + "번 게시글에 좋아요를 눌렀어요!]\n");
                return;
            } else {
                System.out.println("문제가 발생했습니다.");
                return;
            }

        }

    }

    public void changeBgm() {
        while(true) {
            System.out.println("[BGM 변경]");
            String artist = rq.prompt("BGM의 아티스트를 입력해주세요");
            String title = rq.prompt("BGM의 제목 입력해주세요");

            if (!artist.isBlank() && !title.isBlank()) {
                boolean check = service.setBgm(artist, title);
                System.out.println("[BGM을 성공적으로 변경하였습니다]");
                break;
            } else {
                System.out.println("[ARTIST 또는 제목을 1글자 이상 입력해주세요]\n");
            }
        }

    }

    public void changeScreenName() {
        while(true) {
            String newName = rq.prompt("새로운 닉네임을 입력해주세요: ");
            if (!newName.isBlank()) {
                service.setUser(newName.trim());
                System.out.println("닉네임을 성공적으로 변경하였습니다.");
                break;
            } else {
                System.out.println("[닉네임을 1글자 이상 입력해주세요]\n");
            }
        }

    }


}
