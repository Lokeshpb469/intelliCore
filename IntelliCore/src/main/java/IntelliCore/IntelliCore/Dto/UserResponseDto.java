package IntelliCore.IntelliCore.Dto;

import IntelliCore.IntelliCore.Model.User;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserResponseDto {
    private int id;
    private String name;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public UserResponseDto(){

    }

    public UserResponseDto(int id, String name,LocalDateTime createdAt,LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
}
