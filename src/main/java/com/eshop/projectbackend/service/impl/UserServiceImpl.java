package com.eshop.projectbackend.service.impl;

import com.eshop.projectbackend.data.user.domainobject.FirebaseUserData;
import com.eshop.projectbackend.data.user.entity.UserEntity;
import com.eshop.projectbackend.repository.UserRepository;
import com.eshop.projectbackend.service.UserService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    private UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserEntity getEntityByFirebaseUserData(FirebaseUserData firebaseUserData){
        Optional<UserEntity> optionalUserEntity =
                userRepository.findByFirebaseUid(firebaseUserData.getFirebaseUid());

        if (optionalUserEntity.isEmpty()){
            return userRepository.save(new UserEntity(firebaseUserData));
        }
        return optionalUserEntity.get();
    }
}
