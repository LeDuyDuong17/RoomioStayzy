package com.example.RoomioStayzy.services;

import com.example.RoomioStayzy.entities.Comment;
import com.example.RoomioStayzy.repositories.CommentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepository;

    public CommentService(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    public List<Comment> getAllComments() {
        return commentRepository.findAll();
    }

    public Comment getCommentById(Long id) {
        return commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found with ID: " + id));
    }

    public List<Comment> getCommentsByHousingId(Long housingId) {
        return commentRepository.findByHousingId(housingId);
    }

    public List<Comment> getCommentsByStudentId(Long studentId) {
        return commentRepository.findByStudentId(studentId);
    }

    public Comment saveOrUpdateComment(Comment comment) {
        return commentRepository.save(comment);
    }

    public void deleteComment(Long id) {
        if (commentRepository.existsById(id)) {
            commentRepository.deleteById(id);
        } else {
            throw new RuntimeException("Cannot delete comment. ID not found: " + id);
        }
    }
}
