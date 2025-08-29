package co.com.bancolombia.api.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import co.com.bancolombia.api.dto.UserDTO;
import co.com.bancolombia.model.user.User;

@Mapper(componentModel="spring")
public interface UserDTOMapper {
    UserDTO toResponse(User user);
    List<UserDTO> toResponList(List<User> users);
}
