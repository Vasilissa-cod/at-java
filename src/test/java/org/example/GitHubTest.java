package org.example;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class GitHubTest {

    @BeforeAll
    static void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.headless = false; // Показываем браузер для демонстрации
    }

    @Test
    void shouldFindGitHubTestFile() {
        // Открываем страницу репозитория на GitHub
        open("https://github.com/Vasilissa-cod/at-java");
        
        // Ищем файл GitHubTest.java на главной странице репозитория
        $("a[href*='GitHubTest.java']").shouldHave(text("GitHubTest.java"));
    }
}
