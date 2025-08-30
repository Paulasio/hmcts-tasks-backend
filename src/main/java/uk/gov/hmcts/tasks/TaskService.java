package uk.gov.hmcts.tasks;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uk.gov.hmcts.tasks.dto.*;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class TaskService {
    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public TaskResponse create(TaskRequest req) {
        Task t = new Task();
        t.setTitle(req.title());
        t.setDescription(req.description());
        t.setDueDateTime(req.dueDateTime());
        if (req.status() != null && req.status().value() != null) {
            t.setStatus(req.status().value());
        }
        Task saved = repo.save(t);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public TaskResponse get(UUID id) {
        return repo.findById(id).map(this::toResponse)
                .orElseThrow(() -> new NotFoundException("Task not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> getAll() {
        return repo.findAll().stream().map(this::toResponse).toList();
    }

    public TaskResponse update(UUID id, TaskRequest req) {
        Task t = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Task not found: " + id));
        t.setTitle(req.title());
        t.setDescription(req.description());
        t.setDueDateTime(req.dueDateTime());
        if (req.status() != null && req.status().value() != null) {
            t.setStatus(req.status().value());
        }
        return toResponse(t);
    }

    public TaskResponse updateStatus(UUID id, TaskStatus newStatus) {
        Task t = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Task not found: " + id));
        t.setStatus(newStatus);
        return toResponse(t);
    }

    public void delete(UUID id) {
        if (!repo.existsById(id)) {
            throw new NotFoundException("Task not found: " + id);
        }
        repo.deleteById(id);
    }

    private TaskResponse toResponse(Task t) {
        return new TaskResponse(t.getId(), t.getTitle(), t.getDescription(),
                t.getStatus(), t.getDueDateTime(), t.getCreatedAt());
    }
}
