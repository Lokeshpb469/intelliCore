package IntelliCore.IntelliCore.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class LoginRequestDto {
    @Positive(message = "User id must be greater than 0")
    private int id;
    @NotBlank(message = "password cannot be empty")
    private String password;

    public LoginRequestDto(){
    }
}
