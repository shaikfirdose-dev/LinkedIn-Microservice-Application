package com.firdose.linkedinProject.userService.utils;

import static org.mindrot.jbcrypt.BCrypt.*;

public class BCrypt {

    public static String hashPassword(String password){
        return hashpw(password, gensalt());
    }

    public static boolean matchPassword(String password, String hashedPassword){
        return checkpw(password, hashedPassword);
    }
}
