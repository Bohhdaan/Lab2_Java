import java.time.LocalDateTime;

public record CommentRecord(
        long postId,
        String author,
        String content,
        LocalDateTime createdAt
) { }
