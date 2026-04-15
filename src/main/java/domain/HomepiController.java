package domain;

import com.Post;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Scanner;


public class HomepiController {
    private final HomepiService homepiService;
    private final Scanner sc = new Scanner(System.in);


    public HomepiController() {
        homepiService = new HomepiService();
    }



    // Read 메서드
    public void postRead() {
        List<Post> postList = homepiService.findAll();
        System.out.println("-----내 홈피 게시글----\n");
        if (postList.isEmpty()) {
            System.out.println("아직은 게시물이 없어요!\n");
            return;
        }
        System.out.println("| 아이디 | 제목 | 내용 |  ");
        System.out.println("===========================\n");
        for (Post p : postList) {
            System.out.println("%d | %s | %s\n".formatted(p.getId(), p.getTitle(), p.getContent()));
            System.out.println("좋아요: %d".formatted(p.getLikes()));
            System.out.println("------------------------------\n");
        }
    }

    // Create 메서드
    public void postCreate() {
        System.out.print("게시글의 제목을 입력해주세요: ");
        String title = sc.nextLine();
        System.out.print("게시글의 내용을 입력해주세요: ");
        String content = sc.nextLine();
        homepiService.addPost(title, content);
    }

    // Update 메서드

    public void postModify() {
        List<Post> postList = homepiService.findAll();
        System.out.println("어떤글을 수정 할까요?");
        for (Post p : postList) {
            System.out.println("%d: %s".formatted(p.getId(), p.getTitle()));
        }
        System.out.print("수정할 글의 아이디를 입력해주세요: \n");
        String input = sc.nextLine();
        int choiceId;

        try {
            choiceId = Integer.parseInt(input);
        } catch(NumberFormatException e) {
            System.out.println("아이디를 숫자로 입력해주세요");
            return;
        }

        Post p = homepiService.findById(choiceId);
        if(p == null) {
            System.out.println("해당 아이디의 게시글이 없습니다.\n");
            return;
        }
        System.out.println("현재 제목: %s".formatted(p.getTitle()));
        System.out.print("새로운 제목을 입력해주세요: ");
        String newTitle = sc.nextLine();

        System.out.println("현재 내용: %s".formatted(p.getContent()));
        System.out.print("새로운 제목을 입력해주세요: ");
        String newContent = sc.nextLine();

        boolean check = homepiService.updatePost(p, newTitle, newContent);

        if(check) {
            System.out.println("%d번 게시물을 성공적으로 수정하였습니다!".formatted(p.getId()));
        } else {
            System.out.println("번 게시물은 존재하지 않거나 문제가 발생했습니다.".formatted(choiceId));
        }

    }

    // Delete 메서드

    public void postDelete() {
        List<Post> postList = homepiService.findAll();
        System.out.println("어떤글을 삭제 할까요?");
        for (Post p : postList) {
            System.out.println("%d: %s".formatted(p.getId(), p.getTitle()));
        }
        System.out.print("삭제할 글의 아이디를 입력해주세요: ");

        String input = sc.nextLine();
        int choiceId;

        try {
            choiceId = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("아이디를 숫자로 입력해주세요");
            return;
        }

        Post deletePost = homepiService.findById(choiceId);
        if(deletePost == null) {
            System.out.println("해당 아이디의 게시물을 찾을 수 없습니다.");
        }
        homepiService.deletePost(deletePost);
    }

    public void likedPost() {
        List<Post> postList = homepiService.findAll();
        System.out.println("어떤글에 좋아요를 누를까요?");
        for (Post p : postList) {
            System.out.println("%d: %s".formatted(p.getId(), p.getTitle()));
        }
        System.out.print("좋아요 할 글에 아이디를 입력해주세요: ");
        String input = sc.nextLine();
        int choiceId;
        try {
            choiceId = Integer.parseInt(input);
        } catch(NumberFormatException e) {
            System.out.println("아이디를 숫자로 입력해주세요.");
            return;
        }

    }


}
