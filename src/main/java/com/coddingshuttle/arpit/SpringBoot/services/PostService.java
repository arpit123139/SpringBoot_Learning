package com.coddingshuttle.arpit.SpringBoot.services;

import com.coddingshuttle.arpit.SpringBoot.dto.PostDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface PostService {

    public List<PostDTO> getPost();

    PostDTO getPostbyId(Long id);

    PostDTO createPost(PostDTO postDTO);
}
