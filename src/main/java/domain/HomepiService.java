package domain;

import com.Post;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class HomepiService {
    private final List<Post> postList = new ArrayList<>();
    private int id = 0;

    public Post findById(int id) {
        Post postById = postList.stream()
                .filter(e -> e.getId() == id)
                .findFirst()
                .orElse(null);

        return postById;
    }

    public List<Post> findAll() {
        return postList;
    }

    public void addPost(String title, String content) {
        postList.add(new Post(++id, title, content));
    }

    public void deletePost(Post post) {

        postList.removeIf(e -> e.getId() == post.getId());
    }

    public boolean updatePost(Post post, String newTitle, String newContent) {
        if(post == null) {
            System.out.println("해당 아이디를 찾을 수 없습니다.");
            return false;
        }
        post.setTitle(newTitle);
        post.setContent(newContent);
        return true;
    }
}
