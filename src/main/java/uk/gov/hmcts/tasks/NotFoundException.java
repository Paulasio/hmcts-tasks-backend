package uk.gov.hmcts.tasks;
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) { super(message); }
}
