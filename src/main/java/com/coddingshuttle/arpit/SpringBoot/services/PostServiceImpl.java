package com.coddingshuttle.arpit.SpringBoot.services;

import com.coddingshuttle.arpit.SpringBoot.dto.PostDTO;
import com.coddingshuttle.arpit.SpringBoot.entities.PostEntity;
import com.coddingshuttle.arpit.SpringBoot.exception.ResourceNotFoundException;
import com.coddingshuttle.arpit.SpringBoot.repositories.PostRepository;
import lombok.RequiredArgsConstructor;
import org.h2.engine.Mode;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.ReadOnlyBufferException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<PostDTO> getAllpost() {
        return postRepository.findAll().stream().map(postEntity -> modelMapper.map(postEntity,PostDTO.class)).collect(Collectors.toList());


    }

    @Override
    public PostDTO createNewpost(PostDTO inputPost) {
        PostEntity newPost= modelMapper.map(inputPost,PostEntity.class);
       return modelMapper.map(postRepository.save(newPost),PostDTO.class);
    }

    @Override
    public PostDTO getPostByID(Long postId) {
        PostEntity post=postRepository.findById(postId).orElseThrow(()->new ResourceNotFoundException("Post Not Found" +
                " with id "+postId));
        return modelMapper.map(post,PostDTO.class);
    }

    @Override
    public PostDTO updatePost(PostDTO updatePost, Long postId) {
        PostEntity olderPost=postRepository.findById(postId).orElseThrow(()->new ResourceNotFoundException("Not found"));

        updatePost.setId(postId);
        modelMapper.map(updatePost,olderPost);
        PostEntity savedPost=postRepository.save(olderPost);
        return modelMapper.map(savedPost, PostDTO.class);

    }
}
