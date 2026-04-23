package com.shanzhu.dormitory.utils;

public class UserContext {

    private static final ThreadLocal<Object> USER = new ThreadLocal<>();
    private static final ThreadLocal<String> IDENTITY = new ThreadLocal<>();

    public static void setUser(Object user) {
        USER.set(user);
    }

    public static Object getUser() {
        return USER.get();
    }

    public static void setIdentity(String identity) {
        IDENTITY.set(identity);
    }

    public static String getIdentity() {
        return IDENTITY.get();
    }

    public static void clear() {
        USER.remove();
        IDENTITY.remove();
    }
}