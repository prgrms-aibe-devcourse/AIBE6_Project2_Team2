package domain;

import com.Bgm;
import com.Post;

import java.util.ArrayList;
import java.util.List;

public class Repository {
    private final List<Post> postList;
    Bgm bgm;
    String user;
    private int id;

    public Repository() {
        postList = new ArrayList<>();
        bgm = new Bgm("프리스타일", "y");
        user = "유저맨";
        id = 0;
    }

    // 조회 (READ)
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

    // 등록 (CREATE)
    public void addPost(String title, String content) {
        postList.add(new Post(++id, title, content));
    }

    // 삭제 (DELETE)
    public boolean deletePost(Post post) {
        if(post == null) return false;

        return postList.removeIf(e -> e.getId() == post.getId());
    }

    public boolean updatePost(Post post, String newTitle, String newContent) {
        post.setTitle(newTitle);
        post.setContent(newContent);
        return true;
    }

    // 그 외
    public boolean likePost(Post post) {
        int liked = post.getLikes();
        if(liked < 0) {
            return false;
        }
        post.setLikes(++liked);
        return true;
    }

    public Bgm getBgm() {
        return bgm;
    }

    public boolean setBgm(String newArtist, String newTitle) {
        bgm.setArtist(newArtist);
        bgm.setTitle(newTitle);
        return true;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }
}
