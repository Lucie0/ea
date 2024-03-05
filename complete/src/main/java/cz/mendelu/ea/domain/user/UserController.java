package cz.mendelu.ea.domain.user;

import cz.mendelu.ea.utils.exceptions.NotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//4. Prepare `UserController` and methods `getUsers` and `getUserById`.
@RestController
@Validated
@RequestMapping("users")
public class UserController {

    private UserService userService;

    @Autowired
    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping(value = "", produces = "application/json")
    @Valid
    public List<UserResponse> getUsers(){
        return userService
                .getAllUsers()
                .stream()
                .map(UserResponse::new) // premapovani na UserResponse, pretvoreni na jinou tridu
                .toList();
    }

    @GetMapping(value = "/{id}", produces = "application/json")
    @Valid
    public UserResponse getUserById(@PathVariable Long id){
        User user = userService
                .getUserById(id)
                .orElseThrow(NotFoundException::new);

        return new UserResponse(user);
    }

}
