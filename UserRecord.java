import java.time.LocalDate;

public record UserRecord(
        String username,
        String email,
        LocalDate registrationDate,
        UserType type
) { }
