package com.coddingshuttle.arpit.SpringBoot.controllers;

import com.coddingshuttle.arpit.SpringBoot.dto.PostDTO;
import com.coddingshuttle.arpit.SpringBoot.services.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/post")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;
    
    @GetMapping
    public List<PostDTO> getAll(){
        return postService.getPost();

    }
}
