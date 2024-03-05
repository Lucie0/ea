package cz.mendelu.ea.domain.user;

import cz.mendelu.ea.domain.account.AccountService;
import cz.mendelu.ea.utils.exceptions.NotFoundException;
import cz.mendelu.ea.utils.response.ArrayResponse;
import cz.mendelu.ea.utils.response.ObjectResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//4. Prepare `UserController` and methods `getUsers` and `getUserById`.
@RestController
@Validated
@RequestMapping("users")
public class UserController {

    private UserService userService;
    private AccountService accountService;

    @Autowired
    public UserController(UserService userService, AccountService accountService){
        this.userService = userService;
        this.accountService = accountService;
    }

    @GetMapping(value = "", produces = "application/json")
    @Valid
    public ArrayResponse<UserResponse> getUsers(){
        var userResponses =  userService
                .getAllUsers()
                .stream()
                .map(UserResponse::new) // premapovani na UserResponse, pretvoreni na jinou tridu
                .toList();

        return new ArrayResponse<>(userResponses, userResponses.size());
    }

    @GetMapping(value = "/{id}", produces = "application/json")
    @Valid
    public ObjectResponse<UserResponse> getUserById(@PathVariable Long id){

        User user = userService
                .getUserById(id)
                .orElseThrow(NotFoundException::new);

        return new ObjectResponse<>(new UserResponse(user));
    }

    @PostMapping(value = "", produces = "application/json")
    @Valid
    public ObjectResponse<UserResponse> createUser(@RequestBody @Valid UserRequest userRequest){
        User user = new User();

        userRequest.toUser(user, accountService);

//      todo  userService.createUser(user);

        return new ObjectResponse<>(new UserResponse(user));
    }

}
