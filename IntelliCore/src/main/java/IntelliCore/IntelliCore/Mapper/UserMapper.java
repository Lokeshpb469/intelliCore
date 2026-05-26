package IntelliCore.IntelliCore.Mapper;

import IntelliCore.IntelliCore.Dto.UserRequestDto;
import IntelliCore.IntelliCore.Dto.UserResponseDto;
import IntelliCore.IntelliCore.Model.User;

public class UserMapper {
    public static User toEntity(UserRequestDto dto){
        return new User(dto.getId(), dto.getName(),dto.getPassword(), dto.getRole());
    }
    public static UserResponseDto toResponseDto(User user){
        return new UserResponseDto(user.getId()
                , user.getName()
                ,user.getCreatedAt()
                ,user.getUpdatedAt());
    }
}
