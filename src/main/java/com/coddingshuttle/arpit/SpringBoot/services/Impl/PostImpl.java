package com.coddingshuttle.arpit.SpringBoot.services.Impl;

import com.coddingshuttle.arpit.SpringBoot.dto.PostDTO;
import com.coddingshuttle.arpit.SpringBoot.entities.PostEntity;
import com.coddingshuttle.arpit.SpringBoot.entities.UserEntity;
import com.coddingshuttle.arpit.SpringBoot.exceptions.ResourceNotFoundException;
import com.coddingshuttle.arpit.SpringBoot.repositories.PostRepository;
import com.coddingshuttle.arpit.SpringBoot.services.PostService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostImpl implements PostService {

    private final PostRepository postRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<PostDTO> getPost() {

        List<PostDTO> post=postRepository.findAll().stream().map(postEntity -> modelMapper.map(postEntity, PostDTO.class)).collect(Collectors.toList());
        return post;

    }

    @Override
    public PostDTO getPostbyId(Long id) {
        PostEntity postEntity=postRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Post not found with id"+id));
        return modelMapper.map(postEntity,PostDTO.class);
    }

    @Override
    public PostDTO createPost(PostDTO postDTO) {
        UserEntity user= (UserEntity) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        PostEntity postEntity=modelMapper.map(postDTO,PostEntity.class);

        postEntity.setUser(user);
        return modelMapper.map(postRepository.save(postEntity),PostDTO.class);
    }
}
