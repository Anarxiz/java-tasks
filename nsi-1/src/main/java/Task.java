public class Task {
    private final String description;
    private Status status;

    public Task(String description) {
        this.description = description;
        status = Status.NEW;
    }

    public String getDescription() {
        return description;
    }

    public Status getStatus() {
        return status;
    }

    public void complete() {
        if (this.status != Status.NEW) {
            throw new IllegalStateException("Задача уже выполнена");
        }

        this.status = Status.COMPLETED;
    }

    @Override
    public String toString() {
        return (status == Status.COMPLETED ? "[X] " : "[ ] ") + description;
    }

    public enum Status {
        NEW,
        COMPLETED
    }

}
