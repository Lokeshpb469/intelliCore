package IntelliCore.IntelliCore.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class UserRequestDto {

    @Positive(message = "User id must be greater than 0")
    private int id;
    @NotBlank(message = "User name cannot be null")
    private String name;
    @NotBlank(message = "password cannot be empty")
    private String password;
    @NotBlank(message = "Role cannot be empty")
    private String role;
}
