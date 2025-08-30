package uk.gov.hmcts.tasks;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import uk.gov.hmcts.tasks.dto.TaskRequest;
import uk.gov.hmcts.tasks.dto.TaskResponse;
import uk.gov.hmcts.tasks.dto.TaskStatusRequest;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tasks")
@Tag(name = "Tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @Operation(summary = "Create a task")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse create(@RequestBody @Valid TaskRequest req) {
        return service.create(req);
    }

    @Operation(summary = "Get task by id")
    @GetMapping("/{id}")
    public TaskResponse get(@PathVariable("id") UUID id) {
        return service.get(id);
    }

    @Operation(summary = "Get all tasks")
    @GetMapping
    public List<TaskResponse> getAll() {
        return service.getAll();
    }

    @Operation(summary = "Update an entire task (title/description/due/status)")
    @PutMapping("/{id}")
    public TaskResponse update(@PathVariable("id") UUID id, @RequestBody @Valid TaskRequest req) {
        return service.update(id, req);
    }

    @Operation(summary = "Update only task status")
    @PatchMapping("/{id}/status")
    public TaskResponse updateStatus(@PathVariable("id") UUID id, @RequestBody TaskStatusRequest req) {
        if (req == null || req.value() == null) {
            throw new IllegalArgumentException("status is required");
        }
        return service.updateStatus(id, req.value());
    }

    @Operation(summary = "Delete task")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") UUID id) {
        service.delete(id);
    }
}
