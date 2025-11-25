package Pages;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

import Model.TaskModel;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;

import java.time.Duration;
import java.util.Arrays;
import java.util.stream.Collectors;

// открытие уже существующей задачи
public class ExistingTaskPage extends LoadablePage<ExistingTaskPage> {

    private final By TASK_NAME = By.xpath("//label[contains(text(), 'Название')]/following-sibling::div//input | //div[contains(@class, 'task-name')]");
    private final By TASK_DESCRIPTION = By.xpath("//div[contains(@class, 'MuiInputBase-root') and contains(@class, 'MuiInputBase-multiline')]");
    private final By TASK_PROJECT = By.xpath(".//span[text()='Проект']/ancestor::fieldset/preceding-sibling::div[@role='combobox']");
    private final By TASK_PRIORITY = By.xpath("//label[contains(text(), 'Приоритет')]/../div//div[@role='combobox']");
    private final By TASK_STATUS = By.xpath("//label[contains(text(), 'Статус')]/../div//div[@role='combobox' and text() != '']");
    private final By TASK_ASSIGNEE = By.xpath("//span[contains(text(), 'Исполнитель')]/ancestor::fieldset/preceding-sibling::div[@role='combobox']");


    public boolean isTaskNameDisplayed() {
        return $(TASK_NAME).isDisplayed();
    }

    public boolean isTaskDescriptionDisplayed() {
        return $(TASK_DESCRIPTION).isDisplayed();
    }

    public boolean isProjectFieldDisplayed() {
        return $(TASK_PROJECT).isDisplayed();
    }

    public boolean isPriorityFieldDisplayed() {
        return $(TASK_PRIORITY).isDisplayed();
    }

    public boolean isStatusFieldDisplayed() {
        return $(TASK_STATUS).isDisplayed();
    }

    public boolean isAssigneeFieldDisplayed() {
        return $(TASK_ASSIGNEE).isDisplayed();
    }

    // Метод для проверки загрузки страницы
    public boolean isPageLoaded() {
        try {
            $(TASK_NAME).shouldBe(visible, Duration.ofSeconds(10));
            return $(TASK_NAME).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }


    public TaskModel getTaskData()  {
        TaskModel.TaskModelBuilder builder = TaskModel.builder();

        fillTaskName(builder);
        fillTaskDescription(builder);
        fillTaskProject(builder);
        fillTaskPriority(builder);
        fillTaskStatus(builder);
        fillTaskAssignee(builder);

        return builder.build();
    }

    private void fillTaskName(TaskModel.TaskModelBuilder builder) {
        String name = getTaskNameText();
        builder.name(name);
    }

    private void fillTaskDescription(TaskModel.TaskModelBuilder builder) {
        String description = getTaskDescriptionText();
        builder.description(description);
    }

    private void fillTaskProject(TaskModel.TaskModelBuilder builder)  {
        String projectValue = getTaskProjectText();
        TaskModel.Project project = convertToProject(projectValue);
        builder.project(project);
    }

    private void fillTaskPriority(TaskModel.TaskModelBuilder builder) {
        String priorityValue = getTaskPriorityText();
        TaskModel.Priority priority = convertToPriority(priorityValue);
        builder.priority(priority);
    }

    private void fillTaskStatus(TaskModel.TaskModelBuilder builder) {
        String statusValue = getTaskStatusText();
        TaskModel.Status status = convertToStatus(statusValue);
        builder.status(status);
    }

    private void fillTaskAssignee(TaskModel.TaskModelBuilder builder) {
        String assigneeValue = getTaskAssigneeText();
        TaskModel.Assignee assignee = convertToAssignee(assigneeValue);
        builder.assignee(assignee);
    }

    private String getTaskNameText() {
        $(TASK_NAME).shouldBe(visible.because("Поле 'Название' не отображается"), Duration.ofSeconds(5));
        $(TASK_NAME).shouldBe(Condition.and("Элемент готов", visible, Condition.not(Condition.empty)), Duration.ofSeconds(5));
        return $(TASK_NAME).getValue();
    }

    private String getTaskDescriptionText() {
        $(TASK_DESCRIPTION).shouldBe(visible.because("Поле 'Описание' не отображается"), Duration.ofSeconds(5));
        $(TASK_DESCRIPTION).shouldBe(Condition.and("Элемент готов", visible, Condition.not(Condition.empty)), Duration.ofSeconds(5));
        return $(TASK_DESCRIPTION).getText();
    }

    private String getTaskProjectText() {
        $(TASK_PROJECT).shouldBe(visible.because("Поле 'Проект' не отображается"), Duration.ofSeconds(5));
        $(TASK_PROJECT).shouldBe(Condition.and("Элемент готов", visible, Condition.not(Condition.empty)), Duration.ofSeconds(5));

        String text = Selenide.executeJavaScript(
                "return arguments[0].textContent || arguments[0].innerText || arguments[0].value || '';",
                $(TASK_PROJECT)
        ).toString().trim();

        if (text.isEmpty()) {
            text = $(TASK_PROJECT).getAttribute("textContent");
        }
        if (text.isEmpty()) {
            text = $(TASK_PROJECT).getAttribute("innerText");
        }

        return text;
    }

    private String getTaskPriorityText() {
        $(TASK_PRIORITY).shouldBe(visible.because("Поле 'Приоритет' не отображается"), Duration.ofSeconds(5));
        $(TASK_PRIORITY).shouldBe(Condition.and("Элемент готов", visible, Condition.not(Condition.empty)), Duration.ofSeconds(5));
        return $(TASK_PRIORITY).getText();
    }

    public String getTaskStatusText() {
        $(TASK_STATUS).shouldBe(visible.because("Поле 'Статус' не отображается"), Duration.ofSeconds(5));
        $(TASK_STATUS).shouldBe(Condition.and("Элемент готов", visible, Condition.not(Condition.empty)), Duration.ofSeconds(5));
        return $(TASK_STATUS).getText();
    }

    private String getTaskAssigneeText() {
        $(TASK_ASSIGNEE).shouldBe(visible.because("Поле 'Исполнитель' не отображается"), Duration.ofSeconds(5));
        $(TASK_ASSIGNEE).shouldBe(Condition.and("Элемент готов", visible, Condition.not(Condition.empty)), Duration.ofSeconds(5));
        return $(TASK_ASSIGNEE).getText();
    }

    private TaskModel.Project convertToProject(String projectText) {
        if (projectText == null || projectText.trim().isEmpty()) {
            throw new IllegalArgumentException("Текст проекта не может быть пустым. Получено: '" + projectText + "'");
        }

        String cleanedText = projectText.trim().replaceAll("\\p{C}", "");

        return Arrays.stream(TaskModel.Project.values())
                .filter(project -> project.getValue().equals(cleanedText))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Проект '" + cleanedText + "' не найден. Доступные проекты: " +
                                Arrays.stream(TaskModel.Project.values())
                                        .map(p -> p.name() + "='" + p.getValue() + "'")
                                        .collect(Collectors.joining(", "))));
    }

    private TaskModel.Priority convertToPriority(String priorityValue) {
        return Arrays.stream(TaskModel.Priority.values())
                .filter(priority -> priority.getValue().equals(priorityValue))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Приоритет '" + priorityValue + "' не найден. Доступные приоритеты: " +
                                Arrays.toString(TaskModel.Priority.values())));
    }

    private TaskModel.Status convertToStatus(String statusValue) {
        return Arrays.stream(TaskModel.Status.values())
                .filter(status -> status.getValue().equals(statusValue))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Статус '" + statusValue + "' не найден. Доступные статусы: " +
                                Arrays.toString(TaskModel.Status.values())));
    }

    private TaskModel.Assignee convertToAssignee(String assigneeValue) {
        return Arrays.stream(TaskModel.Assignee.values())
                .filter(assignee -> assignee.getValue().equals(assigneeValue))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Исполнитель '" + assigneeValue + "' не найден. Доступные исполнители: " +
                                Arrays.toString(TaskModel.Assignee.values())));
    }

    @Override
    public ExistingTaskPage checkPage() {
        $(TASK_NAME).shouldBe(visible.because("Поле 'Название' не отображается"), Duration.ofSeconds(10));
        $(TASK_STATUS).shouldBe(visible.because("Поле 'Статус' не отображается"), Duration.ofSeconds(10));
        return this;
    }
}