package Tests;


import Model.TaskModel;
import Pages.CreateTaskPage;
import Pages.ExistingTaskPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("3. Test Suite - Поиск задачи")
public class TestSearchTask extends TestBase {

    private final static String NAME_TASK = "Тестовая задача для поиска";
    private final static String DESCRIPTION_TASK = "Описание тестовой задачи для поиска карточки ";

    private final static TaskModel.Project PROJECT = TaskModel.Project.API_REFACTORING;
    private final static TaskModel.Priority PRIORITY = TaskModel.Priority.LOW;
    private final static TaskModel.Assignee ASSIGNEE = TaskModel.Assignee.OLGA_NOVIKOVA;


    @BeforeEach
    @Override
    public void setUp() {
        super.setUp();

        createTestTaskIfNeeded();
    }

    private void createTestTaskIfNeeded() {

        TaskModel taskModel = TaskModel.builder()
                .name(NAME_TASK)
                .description(DESCRIPTION_TASK)
                .project(PROJECT)
                .priority(PRIORITY)
                .assignee(ASSIGNEE)
                .build();


        CreateTaskPage createTaskPage = startIssuesPage.clickButtonCreateTask();
        createTaskPage.createTask(taskModel);


        Integer finallyCount = startIssuesPage.countTask();

        ExistingTaskPage existingTaskPage = startIssuesPage.openTaskByNumber(finallyCount);
        TaskModel taskModelFromPage = existingTaskPage.getTaskData();

        System.out.println("Ожидаемая задача: " + taskModel);
        System.out.println("Фактическая задача: " + taskModelFromPage);
    }



    @DisplayName("Тест-кейс №1: Поиск задачи по имени")
    @Test
    public void testSearchTaskByName() throws Exception {
        startIssuesPage.clickAndInputSearch(NAME_TASK);
        startIssuesPage.getTaskNamesArrayWithValidation();

    }

}
