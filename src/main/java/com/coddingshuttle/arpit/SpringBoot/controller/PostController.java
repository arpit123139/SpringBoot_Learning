package com.coddingshuttle.arpit.SpringBoot.controller;

import com.coddingshuttle.arpit.SpringBoot.dto.PostDTO;
import com.coddingshuttle.arpit.SpringBoot.services.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping
    public List<PostDTO> getPost(){
        return postService.getAllpost();
    }

    @PostMapping
    public PostDTO createNewPost(@RequestBody PostDTO inputPost)
    {
        return postService.createNewpost(inputPost);
    }

    @GetMapping("/{postId}")
    public PostDTO getPostByID(@PathVariable Long postId)
    {
        return postService.getPostByID(postId);
    }

    @PutMapping("/{postId}")
    public PostDTO updatePost(@RequestBody PostDTO updatePost ,@PathVariable Long postId)
    {
        return postService.updatePost(updatePost,postId);
    }


}
