package IntelliCore.IntelliCore.Service;

import IntelliCore.IntelliCore.Dto.UserRequestDto;
import IntelliCore.IntelliCore.Dto.UserResponseDto;
import IntelliCore.IntelliCore.Exception.InvalidInputException;
import IntelliCore.IntelliCore.Mapper.UserMapper;
import IntelliCore.IntelliCore.Model.User;
import IntelliCore.IntelliCore.Repository.UserRepository;
import jakarta.validation.constraints.NotBlank;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import javax.management.InvalidApplicationException;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);


    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponseDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        if (users.isEmpty()) {
            logger.warn("User list is empty");
            throw new InvalidInputException("No users found");
        }

        List<UserResponseDto> responseList = new ArrayList<>();
        for (User user : users) {
            responseList.add(UserMapper.toResponseDto(user));
        }
        return responseList;
    }

    public UserResponseDto addUser(UserRequestDto userDto) {
        logger.info("Attempting to add user: {}", userDto);

        if (userRepository.existsById(userDto.getId())) {
            logger.error("User with id {} already exists", userDto.getId());
            throw new InvalidInputException("User with ID already exists");
        }

        User user = UserMapper.toEntity(userDto);

        User savedUser = userRepository.save(user);

        logger.info("User added successfully");

        return UserMapper.toResponseDto(savedUser);
    }

    public UserResponseDto updateUser(int id, UserRequestDto dto) {
        logger.info("Attempting to update user with id: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new InvalidInputException("User not found with id: " + id));

        user.setName(dto.getName());

        User updatedUser = userRepository.save(user);

        logger.info("User updated successfully");

        return UserMapper.toResponseDto(updatedUser);

    }

    public String deleteUser(int id) {
        logger.info("Attempting to delete user with id: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new InvalidInputException("User not found with id: " + id));

        userRepository.delete(user);

        logger.info("User deleted successfully");

        return "User deleted successfully";
    }

    public String deleteAllUsers() {
        logger.info("Deleting all users");

        if (userRepository.count() == 0) {
            logger.warn("User list is already empty");
            throw new InvalidInputException("User list is empty");
        }

        userRepository.deleteAll();
        logger.info("All users deleted successfully");
        return "Deleted all users successfully";

    }

    public UserResponseDto getUserById(int id){
        logger.info("Fetching user with id : {}",id);
        User user = userRepository.findById(id).orElseThrow(
                () ->new InvalidInputException("User not found with Id : "+id));
        logger.info("User found sucessfully with id : "+id);
        return UserMapper.toResponseDto(user);
    }

    public List<UserResponseDto> findByName(String name){
        logger.info("Searching user by name : {}",name);
        if(name==null||name.trim().isEmpty()){
            logger.info("Name is empty or null");
            throw new InvalidInputException("Name cannot be null or empty");
        }
        List<User> users =  userRepository.findByNameContainingIgnoreCase(name);
        if(users.isEmpty()){
            throw new InvalidInputException("User with name : "+name+"does not exist");
        }
        List<UserResponseDto> responseList = new ArrayList<>();
        for(User user:users){
            responseList.add(UserMapper.toResponseDto(user));
        }
        return responseList;
    }
    public Page<UserResponseDto> getUsersWithPagination(int page,int size,String sortBy,String direction){
        logger.info("Fetching users with pagination: page={}, size={}, sortBy={}, direction={}", page, size, sortBy, direction);

        if (page < 0) {
            throw new InvalidInputException("Page number cannot be negative");
        }
        if (size <= 0) {
            throw new InvalidInputException("Page size must be greater than 0");
        }
        if(!direction.equalsIgnoreCase("desc") && !direction.equalsIgnoreCase("asc")) {
            throw new InvalidInputException("Direction must be asc or desc");
        }

        Sort sort = "desc".equalsIgnoreCase(direction)?Sort.by(sortBy).descending():Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page,size,sort);
        Page<User> userPage = userRepository.findAll(pageable);

        if(userPage.isEmpty()){
            throw new InvalidInputException("No users found in db");
        }
        return userPage.map(UserMapper::toResponseDto);
    }
}