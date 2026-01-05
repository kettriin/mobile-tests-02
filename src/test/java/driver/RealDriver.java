package driver;

import com.codeborne.selenide.WebDriverProvider;
import config.RealConfig;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.aeonbits.owner.ConfigFactory;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;

import javax.annotation.Nonnull;
import java.net.URL;

public class RealDriver implements WebDriverProvider {

    private final RealConfig config = ConfigFactory.create(RealConfig.class, System.getProperties());

    @Nonnull
    @Override
    public WebDriver createDriver(@Nonnull Capabilities capabilities) {

        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName(config.platformName())
                .setAutomationName("UiAutomator2")
                .setDeviceName(config.deviceName())
                .setAppPackage("org.wikipedia")
                .setNoReset(false)
                .setAppWaitForLaunch(false)
                .setAppWaitActivity("*");

        try {
            URL url = new URL("http://localhost:4723/wd/hub");

            return new AndroidDriver(url, options);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create Android driver", e);
        }
    }
}
