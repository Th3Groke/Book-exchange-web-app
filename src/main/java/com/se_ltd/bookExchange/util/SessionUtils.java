package com.se_ltd.bookExchange.util;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

public final class SessionUtils{
    public static final String USER_ID_ATTR = "USER_ID";
    private SessionUtils(){}

    public static Long requireUserId(HttpServletRequest request){
        HttpSession session = request.getSession(false);
        if(session == null || session.getAttribute(USER_ID_ATTR)==null){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Not logged in");
        }
        return (Long) session.getAttribute(USER_ID_ATTR);
    }
}
