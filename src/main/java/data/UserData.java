package data;

import com.github.javafaker.Faker;

public class UserData {

    static Faker user = new Faker();
    public static final String NAME = user.name().firstName() + System.currentTimeMillis();
    public static final String EMAIL = user.name().username().toLowerCase() + System.currentTimeMillis() + "@example.com";
    public static final String PASSWORD = user.regexify("[0-9]{8}");
    public static final String USER_CREATE_PATH = "/api/auth/register";
    public static final String USER_LOGIN_PATH = "/api/auth/login";
    public static final String USER_DELETE_PATH = "/api/auth/user";
}
