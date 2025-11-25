package Tests;

import Pages.StartIssuesPage;

import com.codeborne.selenide.Selenide;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import static com.codeborne.selenide.Selenide.closeWebDriver;

@DisplayName("Класс с тестами, выполняемыми перед всеми тестами и после них")
public abstract class TestBase {
    private final String PATH_MAIN = "https://avito-tech-internship-psi.vercel.app/";
    public StartIssuesPage startIssuesPage;

    @BeforeEach
    public void setUp() {
        Selenide.open(PATH_MAIN);
        startIssuesPage = new StartIssuesPage();
        startIssuesPage.checkPage(); // проверка страницы на открытие и загрузку
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}