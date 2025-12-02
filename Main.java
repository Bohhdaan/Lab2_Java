import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        UserRecord u = new UserRecord(
                "alice",
                "alice@example.com",
                LocalDate.of(2024,1,10),
                UserType.MODERATOR
        );

        System.out.println("User: " + u);

        CommentRecord c = new CommentRecord(
                10,
                u.username(),
                "Hello from comments!",
                LocalDateTime.now()
        );

        System.out.println("Comment: " + c);

        int level = switch (u.type()) {
            case ADMIN -> 3;
            case MODERATOR -> 2;
            case BASIC -> 1;
        };

        System.out.println("Access level: " + level);

        String msg = switch (u.type()) {
            case ADMIN -> "Full control";
            case MODERATOR -> "Moderation rights";
            case BASIC -> "Read-only";
        };

        System.out.println(msg);
    }
}
