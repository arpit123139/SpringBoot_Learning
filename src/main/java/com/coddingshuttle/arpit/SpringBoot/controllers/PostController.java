package com.coddingshuttle.arpit.SpringBoot.controllers;

import com.coddingshuttle.arpit.SpringBoot.dto.PostDTO;
import com.coddingshuttle.arpit.SpringBoot.services.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/post")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @Secured("ROLE_ADMIN")
    @GetMapping
    public List<PostDTO> getAll(){
        return postService.getPost();

    }

    @PreAuthorize("@postSecurity.isOwnerOfPost(#id) or hasRole('ADMIN')")
    @GetMapping("/{id}")
    public PostDTO getPostById(@PathVariable Long id){
        return postService.getPostbyId(id);

    }

    @PostMapping()
    public PostDTO createPost(@RequestBody PostDTO postDTO){
        return postService.createPost(postDTO);

    }


}
