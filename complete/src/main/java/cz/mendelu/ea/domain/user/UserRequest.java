package cz.mendelu.ea.domain.user;

import cz.mendelu.ea.domain.account.Account;
import cz.mendelu.ea.domain.account.AccountService;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.Optional;

// pro odpoved pro uzivatele
@Data
@AllArgsConstructor
public class UserRequest {
    // bez id -- pri vytvareni nepotrebuju

    @NotEmpty
    private String name;

    @NotEmpty
    private String username;

    @NotNull
//    @JsonIgnore
    private List<Long> accountIds;

    public void toUser (User user, AccountService accountService) { // request prevadime na User
        user.setName(name);
        user.setUsername(username);

        List<Account> accounts = accountIds.stream()
                .map(accountService::getAccount)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .toList();

        user.setAccounts(accounts);
        accounts.forEach(acc -> acc.attachUser(user));

    }

}
