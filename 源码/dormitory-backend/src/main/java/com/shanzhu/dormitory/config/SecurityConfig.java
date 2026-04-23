package com.shanzhu.dormitory.config;

import java.util.*;

public class SecurityConfig {

    public static final List<String> ADMIN_PATH = Arrays.asList(
            "/admin/",
            "/stu/",
            "/room/",
            "/notice/",
            "/repair/",
            "/building/",
            "/visitor/"
    );

    public static final List<String> STU_PATH = Arrays.asList(
            "/stu/",
            "/repair/",
            "/notice/",
            "/main/",
            "/room/getMyRoom",
            "/room/checkBedState",
            "/room/checkRoomExist"
    );

    public static final List<String> DORM_PATH = Arrays.asList(
            "/room/",
            "/repair/",
            "/notice/",
            "/main/"
    );
}