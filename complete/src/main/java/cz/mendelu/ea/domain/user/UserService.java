package cz.mendelu.ea.domain.user;

//3. Prepare `UserService`.
//    - Seed users with two test users in the constructor. Do not attach accounts yet.
//    - Prepare a method for getting all users and getting a user by ID.

import cz.mendelu.ea.domain.account.Account;
import cz.mendelu.ea.domain.account.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.image.PackedColorModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private List<User> users;

    @Autowired
    public UserService(AccountService accountService){
        this.users = new ArrayList<>();
        User user1 = new User(-1L, "name","Username", new ArrayList<>());
        users.add(user1);
        users.add(new User(-1L, "name2","Username2", new ArrayList<Account>()));

        accountService.getAccount(1L).ifPresent(account -> {
            user1.attachAccount(account);
            account.attachUser(user1);
        });
    }

    public List<User> getAllUsers(){
        return users;
    }

    public Optional<User> getUserById(Long id){
        return users.stream().filter(user -> user.getId().equals(id)).findFirst();
    }

}
