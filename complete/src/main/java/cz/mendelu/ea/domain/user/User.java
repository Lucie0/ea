package cz.mendelu.ea.domain.user;

//Cviceni 2 - hint
//1. Create `User` data class with attributes in `domain.user` package.
//    - User has id, name, username attributes.
//    - User has a list of references to accounts that this user manages.
//    - Relationship User-Account is M:N.
//2. Add `users` list to `Account` to demonstrate the opposite side of the relation.
//    - Don't forget to add an empty list in Account's constructor.
//3. Prepare `UserService`.
//    - Seed users with two test users in the constructor. Do not attach accounts yet.
//    - Prepare a method for getting all users and getting a user by ID.
//4. Prepare `UserController` and methods `getUsers` and `getUserById`.
//5. No tests yet.

import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.mendelu.ea.domain.account.Account;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

// ma jen svoje puvodni datove atributy
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @NotNull
    private Long id;

    @NotEmpty
    private String name;

    @NotEmpty
    private String username;

    @NotNull
    @JsonIgnore
    private List<Account> accounts;

    public void attachAccount(Account account) {
        this.accounts.add(account);
    }


    // jiz nepotrbujeme
    // pro ziskani ID accountu
//    public List<Long> getAccountIds(){
//        return accounts
//                .stream()
//                .map(Account::getId)
//                .toList();
//    }

}
