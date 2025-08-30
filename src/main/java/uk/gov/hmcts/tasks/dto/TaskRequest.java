package uk.gov.hmcts.tasks.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public record TaskRequest(
        @NotBlank @Size(max = 120) String title,
        @Size(max = 1000) String description,
        @NotNull LocalDateTime dueDateTime,
        TaskStatusRequest status
) {}
