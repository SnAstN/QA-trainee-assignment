package Model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Getter
@Builder
@Setter
public class TaskModel {
    private String name;           // Название
    private String description;    // Описание
    private Project project;        // Проект
    private Priority priority;     // Приоритет
    private Status status;         // Статус (автоматически Backlog при создании)
    private Assignee assignee;     // Исполнитель


    private String backlog;

    public static class TaskModelBuilder {
        private Status status = Status.BACKLOG;
    }

    public enum Project {
        REDESIGN_PRODUCT_CARD("Редизайн карточки товара"),
        PERFORMANCE_OPTIMIZATION("Оптимизация производительности"),
        API_REFACTORING("Рефакторинг API"),
        DATABASE_MIGRATION("Миграция на новую БД"),
        TEST_AUTOMATION("Автоматизация тестирования"),
        KUBERNETES_MIGRATION("Переход на Kubernetes");

        private final String value;

        Project(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }


    public enum Priority {
        LOW("Low"),
        MEDIUM("Medium"),
        HIGH("High");

        private final String value;

        Priority(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }

    public enum Status {
        BACKLOG("Backlog"),
        IN_PROGRESS("InProgress"),
        DONE("Done");

        private final String value;

        Status(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }

    public enum Assignee {
        ALEXANDRA_VETROVA("Александра Ветрова"),
        ILYA_ROMANOV("Илья Романов"),
        DMITRY_KOZLOV("Дмитрий Козлов"),
        EKATERINA_SMIRNOVA("Екатерина Смирнова"),
        ARTEM_BELOV("Артем Белов"),
        OLGA_NOVIKOVA("Ольга Новикова"),
        MAXIM_ORLOV("Максим Орлов");

        private final String value;

        Assignee(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }


    public void changeStatus(Status newStatus) {
        this.status = newStatus;
    }

    public boolean canChangeStatus() {
        return status != null;
    }


    @Override
    public String toString() {
        return "TaskModel{" +
                "name='" + name + '\'' +
                ", description='" + (description != null ? description : "null") + '\'' +
                ", project=" + (project != null ? project.getValue() : "null") +
                ", priority=" + (priority != null ? priority.getValue() : "null") +
                ", status=" + (status != null ? status.getValue() : "null") +
                ", assignee=" + (assignee != null ? assignee.getValue() : "null") +
                '}';
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TaskModel taskModel = (TaskModel) o;
        return Objects.equals(name, taskModel.name) &&
                Objects.equals(description, taskModel.description) &&
                project == taskModel.project &&
                priority == taskModel.priority &&
                status == taskModel.status &&
                assignee == taskModel.assignee;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, description, project, priority, status, assignee);
    }




}