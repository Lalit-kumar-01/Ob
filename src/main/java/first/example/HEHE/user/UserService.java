package first.example.HEHE.user;

public interface UserService {

    User createUser(User user);
    boolean deleteUser(long id);
    String login(User user);
}
