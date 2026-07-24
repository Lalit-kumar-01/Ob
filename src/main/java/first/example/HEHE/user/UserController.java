package first.example.HEHE.user;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("users")
   public User CreateUser(@RequestBody User user){
     return  userService.createUser(user);
   }


   @DeleteMapping("users/{id}")
   public String deleteUser(@PathVariable long id){
            userService.deleteUser(id);
                return "deleted successfully";

   }

  @PostMapping("login")
   public String login(@RequestBody User user){
        return userService.login(user);
   }

}
