package com.eshop.projectbackend.util;

import com.eshop.projectbackend.data.user.domainobject.FirebaseUserData;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

public class JwtUtil {
    public static FirebaseUserData getFirebaseUser(JwtAuthenticationToken jwt) {
        return new FirebaseUserData(jwt);
    }
}
