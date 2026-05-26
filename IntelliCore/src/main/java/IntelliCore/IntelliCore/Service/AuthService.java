package IntelliCore.IntelliCore.Service;

import IntelliCore.IntelliCore.Dto.LoginRequestDto;
import IntelliCore.IntelliCore.Dto.UserRequestDto;
import IntelliCore.IntelliCore.Dto.UserResponseDto;
import IntelliCore.IntelliCore.Exception.InvalidInputException;
import IntelliCore.IntelliCore.Mapper.UserMapper;
import IntelliCore.IntelliCore.Model.User;
import IntelliCore.IntelliCore.Repository.UserRepository;
import IntelliCore.IntelliCore.Security.JwtUtil;
import io.jsonwebtoken.Jwt;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, JwtUtil jwtUtil,PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDto register(UserRequestDto dto){

        if(userRepository.existsById(dto.getId())){
            throw new InvalidInputException("User already exists in db");
        }
        User user = UserMapper.toEntity(dto);
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        User savedUser = userRepository.save(user);
        return UserMapper.toResponseDto(savedUser);
    }

    public String login(LoginRequestDto dto){
        User user = userRepository.findById(dto.getId()).orElseThrow(()->new InvalidInputException("User not found with id : "+dto.getId()));
        if(!passwordEncoder.matches(dto.getPassword(),user.getPassword())){
            throw new InvalidInputException("Invalid Credentials");
        }
        return jwtUtil.generateToken(user.getName(),user.getRole());
    }
}
