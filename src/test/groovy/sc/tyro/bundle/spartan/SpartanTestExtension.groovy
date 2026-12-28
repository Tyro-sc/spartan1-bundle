/*
 * Copyright © ${year} Ovea (d.avenante@gmail.com)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package sc.tyro.bundle.spartan

import io.github.bonigarcia.wdm.WebDriverManager
import io.javalin.Javalin
import org.junit.jupiter.api.extension.AfterAllCallback
import org.junit.jupiter.api.extension.BeforeAllCallback
import org.junit.jupiter.api.extension.ExtensionContext
import org.openqa.selenium.WebDriver
import org.openqa.selenium.chrome.ChromeOptions
import org.openqa.selenium.firefox.FirefoxOptions
import org.slf4j.Logger

import static io.github.bonigarcia.wdm.WebDriverManager.chromedriver
import static io.github.bonigarcia.wdm.WebDriverManager.firefoxdriver
import static io.javalin.http.staticfiles.Location.CLASSPATH
import static java.lang.Boolean.valueOf
import static java.lang.System.getenv
import static java.net.InetAddress.getByName
import static org.slf4j.LoggerFactory.getLogger

/**
 * JUnit 6 extension that starts the embedded Javalin server for the Angular Spartan showcase app,
 * launches Chrome or Firefox via WebDriverManager, and initializes {@link SpartanBundle}.
 */
class SpartanTestExtension implements BeforeAllCallback, AfterAllCallback {
    private static final Logger LOGGER = getLogger(SpartanTestExtension)

    public static String BASE_URL
    private static WebDriver webDriver
    private static WebDriverManager wdm
    private static Javalin app

    private final boolean isCI = valueOf(getenv('CI'))
    private String browser = getenv('browser')?.toLowerCase()

    @Override
    void beforeAll(ExtensionContext extensionContext) throws Exception {
        app = Javalin.create { config ->
            config.staticFiles.add('/webapp', CLASSPATH)
            config.spaRoot.addFile('/', '/webapp/index.html', CLASSPATH)
        }.start(0)

        String hostIp = resolveHostIp()
        BASE_URL = "http://${hostIp}:${app.port()}/"

        if (!browser) {
            LOGGER.info('No Browser selected. Use Chrome')
            browser = 'chrome'
        }

        boolean headless = !isCI && !getenv('DISPLAY')

        switch (browser) {
            case 'firefox':
                wdm = firefoxdriver()
                FirefoxOptions options = new FirefoxOptions()
                options.addArguments('--start-fullscreen')
                options.addArguments('--start-maximized')
                if (headless) {
                    options.addArguments('-headless')
                }
                wdm.capabilities(options)
                break
            case 'chrome':
                wdm = chromedriver()
                ChromeOptions options = new ChromeOptions()
                options.addArguments('--window-size=1920,1080')
                if (headless) {
                    options.addArguments('--headless=new', '--no-sandbox', '--disable-dev-shm-usage')
                } else {
                    options.addArguments('--start-fullscreen')
                }
                wdm.capabilities(options)
                break
            default:
                throw new IllegalStateException("Fail to set browser: ${browser}")
        }

        if (isCI) {
            wdm.browserInDocker()
        }

        webDriver = wdm.create()
        SpartanBundle.init(webDriver)
    }

    @Override
    void afterAll(ExtensionContext extensionContext) throws Exception {
        if (webDriver != null) {
            webDriver.quit()
        }
        if (wdm != null) {
            wdm.quit()
        }
        if (app != null) {
            app.stop()
        }
    }

    private String resolveHostIp() {
        if (!isCI) {
            return '127.0.0.1'
        }
        try (DatagramSocket socket = new DatagramSocket()) {
            socket.connect(getByName('8.8.8.8'), 10002)
            return socket.localAddress.hostAddress
        }
    }
}
