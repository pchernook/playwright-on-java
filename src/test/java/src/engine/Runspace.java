package src.engine;

import com.microsoft.playwright.*;
import src.config.ConfigHub;

public final class Runspace {
    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext context;
    private static Page page;

    public static void start() {
        if (playwright != null) return;
        playwright = Playwright.create();
        String name = ConfigHub.get().browser();
        boolean headed = ConfigHub.get().headed();
        boolean fullscreen = ConfigHub.get().fullscreen();

        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions().setHeadless(!headed);

        switch (name.toLowerCase()) {
            case "firefox" -> browser = playwright.firefox().launch(options);
            case "webkit"  -> browser = playwright.webkit().launch(options);
            default        -> browser = playwright.chromium().launch(options);
        }

        Browser.NewContextOptions contextOptions = new Browser.NewContextOptions();
        if (fullscreen && headed) {
            // Set viewport to specific size
            contextOptions.setViewportSize(1920, 1080);
        }
        context = browser.newContext(contextOptions);
    }

    public static Page page(){ return page; }

    public static void stop() {
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
        context = null; browser = null; playwright = null; page = null;
    }

    public static Page newPage(){
        return context.newPage();
    }
}
