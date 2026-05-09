package com.julie.julieblog.controller;

import com.julie.julieblog.entity.Comment;
import com.julie.julieblog.entity.Post;
import com.julie.julieblog.repository.CommentRepository;
import com.julie.julieblog.repository.PostRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    @GetMapping("/post/{postId}")
    public List<Comment> getComments(@PathVariable Long postId) {
        return commentRepository.findByPostIdOrderByCreatedAtDesc(postId);
    }

    @PostMapping("/post/{postId}")
    public Comment addComment(@PathVariable Long postId, @RequestBody CommentRequest req) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("找不到文章"));
        Comment comment = new Comment();
        comment.setAuthor(req.getAuthor());
        comment.setContent(req.getContent());
        comment.setPost(post);
        return commentRepository.save(comment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long id) {
        commentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Data
    static class CommentRequest {
        private String author;
        private String content;
    }
}
