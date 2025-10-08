package src.config;
import org.aeonbits.owner.ConfigFactory;
public final class ConfigHub {
    private static final SuiteConfig CFG = ConfigFactory.create(SuiteConfig.class, System.getProperties());
    private ConfigHub(){}
    public static SuiteConfig get(){ return CFG; }
}
