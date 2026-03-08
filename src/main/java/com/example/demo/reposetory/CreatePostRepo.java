package com.example.demo.reposetory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.CreatePost;


@Repository
public interface CreatePostRepo extends JpaRepository<CreatePost, Integer> {

	Object save = null;

}
