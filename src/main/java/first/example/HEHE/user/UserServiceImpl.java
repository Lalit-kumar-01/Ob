package first.example.HEHE.user;


import first.example.HEHE.exception.UserAlreadyExistsException;
import first.example.HEHE.exception.UserNotFoundException;
import first.example.HEHE.exception.InvalidCredentialException;
import first.example.HEHE.jwt.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User createUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new UserAlreadyExistsException("user already exists");
        }
        UserEntity userEntity = new UserEntity();
        userEntity.setEmail(user.getEmail());
        userEntity.setPassword(passwordEncoder.encode(user.getPassword()));
        userEntity.setRole(Role.USER);
        userRepository.save(userEntity);
        return user;

    }

    @Override
    public boolean deleteUser(long id) {
        userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("user not found"));
        userRepository.deleteById(id);
        return true;
    }

    @Override
    public String login(User user) {
        UserEntity userEntity = userRepository.findByEmail(user.getEmail()).orElseThrow(() -> new InvalidCredentialException("Invalid email or password"));
        if (!passwordEncoder.matches(user.getPassword(), userEntity.getPassword())) {
            throw new InvalidCredentialException("Invalid email or password");
        }
        return jwtService.generateToken(userEntity.getEmail());
    }
}