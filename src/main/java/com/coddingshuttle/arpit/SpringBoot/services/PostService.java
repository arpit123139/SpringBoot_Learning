package com.coddingshuttle.arpit.SpringBoot.services;

import com.coddingshuttle.arpit.SpringBoot.dto.PostDTO;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

public interface PostService {

    public List<PostDTO> getAllpost();

    public PostDTO createNewpost(PostDTO inputPost);

    public PostDTO getPostByID( Long postId);

    PostDTO updatePost(PostDTO updatePost, Long postId);
}
