package com.coddingshuttle.arpit.SpringBoot.services.Impl;

import com.coddingshuttle.arpit.SpringBoot.dto.PostDTO;
import com.coddingshuttle.arpit.SpringBoot.repositories.PostRepository;
import com.coddingshuttle.arpit.SpringBoot.services.PostService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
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
}
