package com.in.cafe.util;

import com.in.cafe.dao.UserRepository;
import com.in.cafe.dao.VideoRepository;
import com.in.cafe.entity.Video;
import com.in.cafe.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component  //bean or object of this class manage by oc container
public class ServiceUtils {

  /*  @Autowired
    private VideoRepository videoRepository;

    @Autowired
    private UserRepository userRepository;



    public User getUserByEmailOrThrow(String email){

        return userRepository.findByEmail(email).orElseThrow(()-> new ResourceNotFoundException("User Not Found with email:;" +email));
    }

    public User getUserByIdOrThrow(Long id){

        return userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("video  Not Found with id:;" +id));
    }

    public Video getVideoByIdOrThrow(Long id){
        return videoRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("video not found with id;" +id));

    } */

}
