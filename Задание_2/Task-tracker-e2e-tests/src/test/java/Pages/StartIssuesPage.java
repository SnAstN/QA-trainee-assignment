package Pages;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.DisplayName;
import org.openqa.selenium.By;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

//Стартовая страница
public class StartIssuesPage extends LoadablePage<StartIssuesPage> {

    public final By CREATE_TASK_BUTTON = By.xpath("//button[contains(@class, 'MuiButton-containedPrimary') and contains(text(), 'Создать задачу')]");
    public final By WORKING_TASKS_LIST = By.xpath("//div[contains(@class, 'MuiPaper-elevation3')]");

    public final By TASK_CARDS = By.xpath("//div[contains(@class, 'MuiPaper-root') and contains(@class, 'MuiPaper-outlined')]");


    public final By SEARCH_INPUT = By.xpath("//input[@placeholder='Поиск']");


    private final By SEARCH_RESULTS = By.xpath("//h6[contains(@class, 'MuiTypography-subtitle1')]");


    @Override
    public StartIssuesPage checkPage() { // Минимальный набор проверок для уверенности, что страница загрузилась
        $(CREATE_TASK_BUTTON).shouldBe(visible.because("Кнопка создать задачу не отображается"));
        $(WORKING_TASKS_LIST).shouldBe(visible.because("Блок, в котором находятся заполненные задачи не отображается"));
        return this;
    }

    public CreateTaskPage clickButtonCreateTask(){
        $(CREATE_TASK_BUTTON).shouldBe(visible.because("Кнопка создать задачу не отображается")).click();
        return new CreateTaskPage();
    }

    // подсчет количества задач
    public Integer countTask(){

        $(WORKING_TASKS_LIST).shouldBe(visible.because("Элемент, в котором находятся все задачи не отображается"));

        $$(TASK_CARDS).shouldHave(CollectionCondition.sizeGreaterThan(0)
                .because("Должна быть хотя бы одна задача"));

        return $$(TASK_CARDS).size();
    }


    // открыть карточку с определенным номером
    public ExistingTaskPage openTaskByNumber(Integer number){

        $(WORKING_TASKS_LIST).shouldBe(visible);

        $$(TASK_CARDS).shouldHave(CollectionCondition.sizeGreaterThan(0)
                .because("Нет задач для открытия"));

        int totalTasks = $$(TASK_CARDS).size();
        if (number < 1 || number > totalTasks) {
            throw new IllegalArgumentException("Номер задачи должен быть от 1 до " + totalTasks + ". Получено: " + number);
        }

        ElementsCollection taskCards = $$(TASK_CARDS);

        taskCards.get(number - 1)
                .shouldBe(visible.because("Задача №" + number + " не видна"))
                .shouldBe(enabled.because("Задача №" + number + " не кликабельна"))
                .click();

        return new ExistingTaskPage();
    }


    public void clickAndInputSearch(String value) {

        $(SEARCH_INPUT)
                .shouldBe(visible, Duration.ofSeconds(10))
                .shouldBe(interactable, Duration.ofSeconds(15))
                .click();

        $(SEARCH_INPUT)
                .setValue(value);
    }



    public String[] getTaskNamesArrayWithValidation() {
        $(SEARCH_RESULTS).shouldBe(Condition.visible, Duration.ofSeconds(15));

        ElementsCollection elements = $$(SEARCH_RESULTS);

        if (elements.isEmpty()) {
            System.out.println("Элементы не найдены по локатору: " + SEARCH_RESULTS);
            return new String[0]; // возвращаем пустой массив
        }


        String[] taskNames = elements.asFixedIterable().stream()
                .map(SelenideElement::getText)
                .map(String::trim)
                .filter(text -> !text.isEmpty())
                .toArray(String[]::new);

        System.out.println("Найдено элементов: " + taskNames.length);
        System.out.println("Содержимое массива: " + Arrays.toString(taskNames));

        return taskNames;
    }





}
