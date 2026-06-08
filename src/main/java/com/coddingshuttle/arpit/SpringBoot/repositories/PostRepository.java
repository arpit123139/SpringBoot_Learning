package com.coddingshuttle.arpit.SpringBoot.repositories;

import com.coddingshuttle.arpit.SpringBoot.entities.PostEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<PostEntity,Long> {
}
