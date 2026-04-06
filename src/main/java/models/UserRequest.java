
package models;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class UserRequest {
    private String email;
    private String password;
    private String username;
    private String role;
}
