package Pages;


import Model.TaskModel;
import org.openqa.selenium.By;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

import static com.codeborne.selenide.Condition.text;

public class CreateTaskPage extends LoadablePage<CreateTaskPage>{

    private final By PAGE_TITLE = By.xpath("//h5[normalize-space()='Создание задачи']");
    private final By TASK_NAME_INPUT = By.xpath("//label[contains(text(), 'Название')]/following-sibling::div//input");
    private final By TASK_DESCRIPTION_INPUT = By.id(":r8:");
    private final By TASK_PROJECT_LIST = By.xpath(".//span[text()='Проект']/ancestor::fieldset/preceding-sibling::div[@role='combobox']");
    private final By TASK_PRIORITY_LIST = By.xpath("//label[contains(text(), 'Приоритет')]/../div//div[@role='combobox']");
    private final By TASK_ASSIGNEE_LIST = By.xpath(".//span[contains(text(), 'Исполнитель')]/ancestor::fieldset/preceding-sibling::div[@role='combobox']");
    private final By DROPDOWN_LIST = By.xpath("//ul[@role='listbox']");
    private final By CREATE_BUTTON = By.xpath("//button[normalize-space()='Создать']");


    // установка значений для всех параметров
    public void createTask(TaskModel taskModel) {
        fillTaskName(taskModel.getName());
        fillDescription(taskModel.getDescription());
        selectProject(taskModel.getProject().getValue());
        selectPriority(taskModel.getPriority().getValue());
        selectAssignee(taskModel.getAssignee().getValue());

        clickCreateButton();
        $(PAGE_TITLE).shouldNotBe(visible, Duration.ofSeconds(40));
    }

    // установка имени
    public CreateTaskPage fillTaskName(String taskName) {
        $(TASK_NAME_INPUT)
                .shouldBe(enabled.because("Поле для ввода имени задачи не доступно для ввода"))
                .setValue(taskName);
        return this;
    }

    // установка описания задачи
    public CreateTaskPage fillDescription(String description) {
        $(TASK_DESCRIPTION_INPUT)
                .shouldBe(enabled.because("Поле для ввода описания задачи не доступно для ввода"))
                .setValue(description);
        return this;
    }

    // выбор проекта
    public CreateTaskPage selectProject(String projectName) {
        selectFromDropdown(TASK_PROJECT_LIST, projectName, "проект");
        return this;
    }

    // выбор приоритета
    public CreateTaskPage selectPriority(String priority) {
        selectFromDropdown(TASK_PRIORITY_LIST, priority, "приоритет");
        return this;
    }

    // выбор исполнителя
    public CreateTaskPage selectAssignee(String assignee) {
        selectFromDropdown(TASK_ASSIGNEE_LIST, assignee, "исполнитель");
        return this;
    }


    // обработка работы со списками
    private void selectFromDropdown(By dropdownLocator, String value, String fieldName) {
        $(dropdownLocator)
                .shouldBe(visible.because("Поле для выбора " + fieldName + " не отображается"))
                .click();

        $(DROPDOWN_LIST)
                .shouldBe(visible.because("Выпадающий список " + fieldName + " не отображается"))
                .$$("li")
                .findBy(text(value))
                .shouldBe(visible.because(fieldName + " '" + value + "' не найден в списке"))
                .click();
    }

    // нажатие на кнопку создания
    public void clickCreateButton() {
        $(CREATE_BUTTON)
                .shouldBe(enabled.because("Кнопка 'Создать' не активна"))
                .click();

    }


    @Override
    public CreateTaskPage checkPage() {
        $(PAGE_TITLE).shouldBe(visible.because("Заголовок страницы создания задачи не отображается"));
        $(TASK_NAME_INPUT).shouldBe(visible.because("Поле ввода 'Название' не отображается"));
        $(CREATE_BUTTON).shouldBe(visible.because("Кнопка 'Создать' не отображается"));
        return this;
    }
}

