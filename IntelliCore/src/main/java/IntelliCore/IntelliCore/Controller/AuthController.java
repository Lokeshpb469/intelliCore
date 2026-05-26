package IntelliCore.IntelliCore.Controller;

import IntelliCore.IntelliCore.Dto.LoginRequestDto;
import IntelliCore.IntelliCore.Dto.UserRequestDto;
import IntelliCore.IntelliCore.Response.ApiResponse;
import IntelliCore.IntelliCore.Service.AuthService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService ;

    public AuthController(AuthService authService){
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@Valid @RequestBody UserRequestDto dto){
        ApiResponse response = new ApiResponse("user Registered Sucessfully",authService.register(dto));
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@Valid @RequestBody LoginRequestDto dto ){
        String token = authService.login(dto);
        return ResponseEntity.ok(new ApiResponse("Login successful",token));
    }
}
