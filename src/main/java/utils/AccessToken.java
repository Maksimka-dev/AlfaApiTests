package utils;

import api.UserApi;
import models.UserRequest;

public class AccessToken {

    private static String accessToken;

    private AccessToken() {
    }

    public static String getToken() {

        if (accessToken == null) {

            UserApi userApi = new UserApi();
            UserRequest userRequest = UserRequest.builder()
                    .email(FakeData.email())
                    .password(FakeData.password())
                    .username(FakeData.userName())
                    .role(FakeData.role())
                    .build();

            userApi.userRegister(userRequest);
            var login = userApi.userLogin(userRequest);

            accessToken = login.getCookie("accessToken");
        }

        return accessToken;
    }
}
