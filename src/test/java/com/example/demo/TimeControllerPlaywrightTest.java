package com.example.demo;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class TimeControllerPlaywrightTest {

    @LocalServerPort
    private int port;

    private static Playwright playwright;
    private static Browser browser;

    @BeforeAll
    static void launchBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch();
    }

    @AfterAll
    static void closeBrowser() {
        playwright.close();
    }

    @Test
    void shouldReturnCurrentTime() {
        BrowserContext context = browser.newContext();
        Page page = context.newPage();

        page.navigate("http://localhost:" + port + "/time");

        // Take a screenshot
        page.screenshot(
                new Page.ScreenshotOptions().setPath(java.nio.file.Paths.get("build/screenshots/time_test.png")));

        String content = page.textContent("body");
        System.out.println("Time content: " + content);

        assertNotNull(content);
        assertTrue(content.contains("20") && content.contains("T"),
                "Time response should look like an ISO date time string");

        context.close();
    }
}
