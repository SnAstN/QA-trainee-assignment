package Tests;

import Model.TaskModel;
import Pages.CreateTaskPage;
import Pages.ExistingTaskPage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;

import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("1. Test Suite - Класс с тестами, которые проверяют возможность открытия карточек задач")
public class TestOpenTaskCards extends TestBase {

    // данные для тестовой задачи
    private final static String NAME_TASK = "Тестовая задача для открытия";
    private final static String DESCRIPTION_TASK = "Описание тестовой задачи для проверки открытия карточки";
    private final static TaskModel.Project PROJECT = TaskModel.Project.REDESIGN_PRODUCT_CARD;
    private final static TaskModel.Priority PRIORITY = TaskModel.Priority.MEDIUM;
    private final static TaskModel.Assignee ASSIGNEE = TaskModel.Assignee.ALEXANDRA_VETROVA;

    private int taskCountAfterCreation = 0;

    @BeforeEach
    @Override
    public void setUp() {
        super.setUp();

        createTestTaskIfNeeded();
    }

    private void createTestTaskIfNeeded() {
        Integer taskCountBeforeCreation = startIssuesPage.countTask();

        if (taskCountBeforeCreation == 0) {
            TaskModel taskModel = TaskModel.builder()
                    .name(NAME_TASK)
                    .description(DESCRIPTION_TASK)
                    .project(PROJECT)
                    .priority(PRIORITY)
                    .assignee(ASSIGNEE)
                    .build();

            CreateTaskPage createTaskPage = startIssuesPage.clickButtonCreateTask();
            createTaskPage.createTask(taskModel);

            taskCountAfterCreation = startIssuesPage.countTask();
        } else {
            taskCountAfterCreation = taskCountBeforeCreation;
        }
    }

    @DisplayName("Тест-кейс №1: Открытие карточки задачи по индексу")
    @Test
    public void testOpenTaskCardByIndex()  throws Exception{
        assertTrue(taskCountAfterCreation > 0, "Должна быть создана хотя бы одна задача для открытия");
        Thread.sleep(4000);
        // открытие первой задачи
        ExistingTaskPage existingTaskPage = startIssuesPage.openTaskByNumber(1);
        Thread.sleep(4000);
        assertTrue(existingTaskPage.checkPage().isPageLoaded(), "Страница задачи должна быть открыта");

        assertAll("Проверка элементов карточки задачи",
                () -> assertTrue(existingTaskPage.isTaskNameDisplayed(), "Название задачи должно отображаться"),
                () -> assertTrue(existingTaskPage.isTaskDescriptionDisplayed(), "Описание задачи должно отображаться"),
                () -> assertTrue(existingTaskPage.isProjectFieldDisplayed(), "Поле проекта должно отображаться"),
                () -> assertTrue(existingTaskPage.isPriorityFieldDisplayed(), "Поле приоритета должно отображаться"),
                () -> assertTrue(existingTaskPage.isStatusFieldDisplayed(), "Поле статуса должно отображаться"),
                () -> assertTrue(existingTaskPage.isAssigneeFieldDisplayed(), "Поле исполнителя должно отображаться")
        );
    }
}