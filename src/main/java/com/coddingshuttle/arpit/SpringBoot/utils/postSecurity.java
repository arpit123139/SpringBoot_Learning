package com.coddingshuttle.arpit.SpringBoot.utils;

import com.coddingshuttle.arpit.SpringBoot.entities.PostEntity;
import com.coddingshuttle.arpit.SpringBoot.entities.UserEntity;
import com.coddingshuttle.arpit.SpringBoot.exceptions.ResourceNotFoundException;
import com.coddingshuttle.arpit.SpringBoot.repositories.PostRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Slf4j
@Component
public class postSecurity {

    private final PostRepository postRepository;

    public boolean isOwnerOfPost(Long postId){

        log.info("Under Post Security");
        UserEntity user= (UserEntity) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        PostEntity post=postRepository.findById(postId).orElseThrow(()-> new ResourceNotFoundException("Post not found" +
                "with"+postId));

        return post.getUser().getId()==user.getId();
    }
}
