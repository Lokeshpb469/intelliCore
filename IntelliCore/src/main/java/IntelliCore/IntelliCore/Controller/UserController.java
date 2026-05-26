package IntelliCore.IntelliCore.Controller;

import IntelliCore.IntelliCore.Dto.UserRequestDto;
import IntelliCore.IntelliCore.Dto.UserResponseDto;
import IntelliCore.IntelliCore.Exception.InvalidInputException;
import IntelliCore.IntelliCore.Model.User;
import IntelliCore.IntelliCore.Response.ApiResponse;
import IntelliCore.IntelliCore.Service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.resilience.annotation.EnableResilientMethods;
import org.springframework.web.bind.annotation.*;

import java.net.http.HttpResponse;
import java.util.List;

@Tag(name = "User Controller" , description = "API for managing Users")
@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService ;
    public UserController(UserService userService){
        this.userService = userService;
    }

    @Operation(summary = "Get all users",description = "Fetch all users from database")
    @GetMapping
    public ResponseEntity<ApiResponse> getAllUsers(HttpServletRequest request){
        String role = (String)request.getAttribute("role");
        if(!"ADMIN".equalsIgnoreCase(role) && !"USER".equalsIgnoreCase(role)){
            throw new InvalidInputException("Access Denied");
        }
        ApiResponse response = new ApiResponse("Sucessfully fetched all users",userService.getAllUsers());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Operation(summary = "Get ")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getUserById(@PathVariable int id, HttpServletRequest request){

        UserResponseDto savedUSer = userService.getUserById(id);
        ApiResponse response = new ApiResponse("Sucessfully fetched user with id : "+id,savedUSer);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }


    @Operation(summary = "Add new user", description = "Create and Save user in Database")
    @PostMapping
    public ResponseEntity<ApiResponse> addUser(@Valid @RequestBody UserRequestDto user){
        UserResponseDto savedUser = userService.addUser(user);
         ApiResponse response = new ApiResponse("Sucessfully added user",savedUser);
         return new ResponseEntity<>(response,HttpStatus.CREATED);
    }

    @Operation(summary = "Delete all users",description = "Delete all users from database")
    @DeleteMapping
    public ResponseEntity<ApiResponse> deleteAllUsers(HttpServletRequest request){
        String role = (String)request.getAttribute("role");
        if(!"ADMIN".equalsIgnoreCase(role)){
            throw new InvalidInputException("Access Denied");
        }
        String deleteAll = userService.deleteAllUsers();
        ApiResponse response = new ApiResponse(deleteAll,null);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Operation(summary = "update user",description="Update existing user details")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateUser(@PathVariable int id,@Valid@RequestBody UserRequestDto updatedUser){
        UserResponseDto savedUser = userService.updateUser(id,updatedUser);
        ApiResponse response = new ApiResponse("Successfully updated user",savedUser);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @Operation(summary = "Delete user",description = "Delete user by id")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deletedUSer(@PathVariable int id,HttpServletRequest request){
        String role =(String) request.getAttribute("role");
        if(!"ADMIN".equalsIgnoreCase(role)){
            throw new InvalidInputException("Access Denied");
        }
        String userDeletedMessage = userService.deleteUser(id);
        ApiResponse response = new ApiResponse(userDeletedMessage,null);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @Operation(summary = "fetching user by name",description = "finding users with given name")
    @GetMapping("/Search")
    public ResponseEntity<ApiResponse> findByName(@RequestParam String name){
        ApiResponse response = new ApiResponse("User fetched by name Successfully ny name : "+name,userService.findByName(name));
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @Operation(summary = "Get users with paginated",description = "fetch paginated and sorted users")
    @GetMapping("/page")
    public ResponseEntity<ApiResponse> getUsersWithPagination(
            @RequestParam int page,@RequestParam int size,
            @RequestParam String sortBy,@RequestParam String direction) {
        Page<UserResponseDto> userPage = userService.getUsersWithPagination(page, size, sortBy, direction);
        ApiResponse response = new ApiResponse("Users fetched sucessfully", userPage);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
