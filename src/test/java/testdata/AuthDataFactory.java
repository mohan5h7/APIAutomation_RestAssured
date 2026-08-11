package testdata;


import pojo.auth.AuthRequest;


public class AuthDataFactory {

    private AuthDataFactory() {
    }

    public static AuthRequest createAuthRequest() {

        String username = System.getProperty("username");
        String password = System.getProperty("password");

        if (username == null || password == null) {
            throw new RuntimeException(
                "Username and password must be provided through runtime configuration."
            );
        }

        AuthRequest request = new AuthRequest();

        request.setUsername(username);
        request.setPassword(password);

        return request;
    }
}