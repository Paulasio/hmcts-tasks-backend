package uk.gov.hmcts.tasks.dto;

import uk.gov.hmcts.tasks.TaskStatus;
import java.time.LocalDateTime;
import java.util.UUID;

public record TaskResponse(
        UUID id,
        String title,
        String description,
        TaskStatus status,
        LocalDateTime dueDateTime,
        LocalDateTime createdAt
) {}
