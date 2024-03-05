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
    public List<User> getUsers(){
        return userService
                .getAllUsers();
    }

    @GetMapping(value = "/{id}", produces = "application/json")
    @Valid
    public User getUserById(@PathVariable Long id){
        return userService
                .getUserById(id)
                .orElseThrow(NotFoundException::new);
    }

}
