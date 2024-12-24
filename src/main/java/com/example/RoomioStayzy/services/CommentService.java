package com.example.RoomioStayzy.services;

import com.example.RoomioStayzy.entities.Comment;
import com.example.RoomioStayzy.entities.User;
import com.example.RoomioStayzy.repositories.CommentRepository;
import com.example.RoomioStayzy.repositories.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final EmailService emailService; // Service gửi email
    private  final UserRepository userRepository;
    public CommentService(CommentRepository commentRepository, EmailService emailService, UserRepository userRepository) {
        this.commentRepository = commentRepository;
        this.emailService = emailService;
        this.userRepository = userRepository;
    }
    public Comment saveComment(Comment comment) throws Exception {
        Comment savedComment = commentRepository.save(comment);
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof UserDetails) {
            String username = authentication.getName();
            emailService.sendHtmlEmail(
                    comment.getHousing().getOwner().getEmail(),
                    "" ,
                    comment.getHousing().getOwner().getUsername(),
                    username,
                    comment.getContent(),
                    comment.getCreatedAt().toString(),
                    "http://localhost:8081/house/detail/1"
                    );
        }
        return savedComment;
    }
    public Comment updateComment(Comment comment) {
        return commentRepository.save(comment);
    }

    public List<Comment> getAllComments() {
        return commentRepository.findAll();
    }

    public Optional<Comment> getCommentById(Long id) {
        return commentRepository.findById(id);
    }
    public List<Comment> getCommentsByHousingId(Long housingId) {
        return commentRepository.findByHousingId(housingId);
    }

    // Delete a comment by ID
    public void deleteComment(Long id) {
        commentRepository.deleteById(id);
    }
}
