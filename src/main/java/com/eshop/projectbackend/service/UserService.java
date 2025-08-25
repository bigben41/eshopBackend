package com.eshop.projectbackend.service;

import com.eshop.projectbackend.data.user.domainobject.FirebaseUserData;
import com.eshop.projectbackend.data.user.entity.UserEntity;

public interface UserService {
    UserEntity getEntityByFirebaseUserData(FirebaseUserData firebaseUserData);
}
