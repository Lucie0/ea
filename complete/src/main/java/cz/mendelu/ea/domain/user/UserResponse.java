package cz.mendelu.ea.domain.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.mendelu.ea.domain.account.Account;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

// pro odpoved pro uzivatele
@Data
@AllArgsConstructor
public class UserResponse {

    @NotNull
    private Long id;

    @NotEmpty
    private String name;

    @NotEmpty
    private String username;

    @NotNull
//    @JsonIgnore
    private List<Long> accountIds;

    public UserResponse (User user) {
        this.id = user.getId();
        this.name = user.getName();
        this.username = user.getUsername();
        this.accountIds = user.getAccounts()
                .stream()
                .map(Account::getId)
                .toList();
    }

}
