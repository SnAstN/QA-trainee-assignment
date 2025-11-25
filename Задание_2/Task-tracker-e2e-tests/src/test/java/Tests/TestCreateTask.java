package Tests;

import Model.TaskModel;
import Pages.CreateTaskPage;

import Pages.ExistingTaskPage;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("1. Test Suite - Класс с тестами, которые проверяют возможность создания задачи")
public class TestCreateTask extends TestBase{

    // данные для теста
    public final static String NAME_TASK = "Тестовая задача";
    public final static String DESCRIPTION_TASK = "Описание тестовой задачи1";
    public final static TaskModel.Project PROJECT = TaskModel.Project.REDESIGN_PRODUCT_CARD;
    public final static TaskModel.Priority PRIORITY = TaskModel.Priority.HIGH;
    public final static TaskModel.Assignee ASSIGNEE = TaskModel.Assignee.MAXIM_ORLOV;


    @DisplayName("Тест-кейc №1: Создание задачи c с заполнением всех обязательных полей и валидными данными")
    @Test
    public void testCreateNewTaskWithAllMandatoryFieldsValid() throws Exception {

        Integer beginningCount = startIssuesPage.countTask();

        // создание объекта задачи
        TaskModel taskModel = TaskModel.builder()
                .name(NAME_TASK)
                .description(DESCRIPTION_TASK)
                .project(PROJECT)
                .priority(PRIORITY)
                .assignee(ASSIGNEE)
                .build();

        // создание задачи
        CreateTaskPage createTaskPage = startIssuesPage.clickButtonCreateTask();
        createTaskPage.createTask(taskModel);


        // проверка создания задачи
        Integer finallyCount = startIssuesPage.countTask(); // количество задач после создания задачи

        // Открытие последнюю созданную задачу
        ExistingTaskPage existingTaskPage = startIssuesPage.openTaskByNumber(finallyCount);
        TaskModel taskModelFromPage = existingTaskPage.getTaskData();

        System.out.println("Ожидаемая задача: " + taskModel);
        System.out.println("Фактическая задача: " + taskModelFromPage);

        assertAll("Проверка создания задачи",
                () -> assertTrue(finallyCount >= beginningCount + 1,
                        "Количество задач должно увеличиться минимум на 1"),
                () -> {
                    // Проверяем совпадение полей созданной задачи
                    int matchedFields = 0;

                    if (taskModel.getName().equals(taskModelFromPage.getName())) {
                        matchedFields++;
                    }

                    if (taskModel.getDescription().equals(taskModelFromPage.getDescription())) {
                        matchedFields++;
                    }

                    if (taskModel.getProject() == taskModelFromPage.getProject()) {
                        matchedFields++;
                    }

                    if (taskModel.getPriority() == taskModelFromPage.getPriority()) {
                        matchedFields++;
                    }

                    if (taskModel.getStatus() == taskModelFromPage.getStatus()) {
                        matchedFields++;
                    }

                    if (taskModel.getAssignee() == taskModelFromPage.getAssignee()) {
                        matchedFields++;
                    }

                    assertTrue(matchedFields == 6,
                            "Должно совпасть 6 полей. Совпало: " + matchedFields +
                                    ". Ожидалось: " + taskModel +
                                    ". Фактически: " + taskModelFromPage);
                }
        );



    }



}
