package domain;

import com.Bgm;
import com.Post;

import java.util.ArrayList;
import java.util.List;

public class Service {

    private final Repository repository;

    public Service() {
        repository = new Repository();
    }

    public List<Post> findAll() {
        return repository.findAll();
    }

    public Post findById(int id) {
        Post postById = repository.findById(id);
        return postById;
    }

    public void addPost(String title, String content) {
        repository.addPost(title, content);
    }

    public boolean deletePost(Post post) {
        if(post == null) return false;
        return repository.deletePost(post);
    }

    public boolean updatePost(Post post, String newTitle, String newContent) {
        if(post == null) {
            System.out.println("해당 아이디를 찾을 수 없습니다.");
            return false;
        }
        repository.updatePost(post, newTitle, newContent);

        return true;
    }

    public boolean likePost(Post post) {
        return repository.likePost(post);
    }

    public Bgm getBgm() {
        return repository.getBgm();
    }

    public boolean setBgm(String newArtist, String newTitle) {

        return repository.setBgm(newArtist, newTitle);
    }

    public String getUser() {
        return repository.getUser();
    }

    public void setUser(String user) {
        repository.setUser(user);
    }



}
