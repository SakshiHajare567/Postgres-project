import com.example.Book.my.show.common.JwtUtil;
import com.example.Book.my.show.common.LoginRequest;
import com.example.Book.my.show.entity.User;
import com.example.Book.my.show.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String login(LoginRequest request) {

        User user = userRepository.findByUsername(request.getUsername());

        if (user == null) {
            throw new RuntimeException("User not found");
        }

        if (!user.getPassWord().equals(request.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return JwtUtil.generateToken(user.getUsername());
    }
}