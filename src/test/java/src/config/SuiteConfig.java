package src.config;
import org.aeonbits.owner.Config;
import org.aeonbits.owner.Config.Sources;

@Sources({"classpath:framework.properties"})
public interface SuiteConfig extends Config {
    @Key("baseUrl") @DefaultValue("https://www.saucedemo.com/")
    String baseUrl();
    @Key("browser") @DefaultValue("chromium")
    String browser();
    @Key("headed") @DefaultValue("false")
    boolean headed();
    @Key("fullscreen") @DefaultValue("false")
    boolean fullscreen();
}
