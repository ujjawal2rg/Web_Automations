# SauceDemo BDD UI automation

Java 17+, Gradle, Serenity BDD, Cucumber, and Selenium WebDriver are used to
exercise the SauceDemo shopping checkout flow with page objects.

## Run the end-to-end scenario

Make sure Chrome is installed and the ChromeDriver version matches it. The
default driver path is:

`C:\chromedriver\chromedriver-win64\chromedriver.exe`

Run the scenario and generate the Serenity report:

```powershell
.\gradlew.bat clean test
```

The test task generates the report at
`target\site\serenity\index.html`. To override the ChromeDriver path, use the
`chromedriverPath` Gradle property:

```powershell
.\gradlew.bat clean test -PchromedriverPath="C:\path\to\chromedriver.exe"
```

Alternatively, set the `CHROMEDRIVER_PATH` environment variable. The public
SauceDemo test account used by the feature is `standard_user` /
`secret_sauce`.

The `login_failure_screenshots.feature` scenarios intentionally assert
incorrect login error messages. They are expected to fail so you can inspect
failure screenshots in the Serenity report; because of these examples, the
full test command exits with a failure status.
