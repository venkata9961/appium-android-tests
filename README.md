# Appium Android Tests

Mobile test automation basics with **Appium + UiAutomator2 + Java + TestNG**, running against the Android **Settings** app on an emulator.

This is a learning project (Week 12, Day 1).

## Tech stack

| Tool | Version / note |
|---|---|
| Java (JDK) | 17 or newer |
| Maven | 3.9+ |
| Appium server | 3.x |
| Appium driver | UiAutomator2 |
| Appium Java client | 10.1.1 |
| Selenium | 4.43.0 |
| TestNG | test runner |
| Android Studio | SDK, platform-tools, emulator |
| Appium Inspector | inspect elements and pick locators |

## Project structure

```
appium-android-tests/
├── pom.xml
├── README.md
└── src/test/java/...
    ├── BaseMobileTest.java     # starts and stops the Appium driver
    ├── SettingsAppTest.java    # tests on the Settings screens
    └── GestureDemoTest.java    # scroll / swipe gestures
```

Adjust the paths above if your package folders differ.

## Prerequisites

1. **JDK installed** and `JAVA_HOME` set.
2. **Android SDK installed** with `ANDROID_HOME` set, and `%ANDROID_HOME%\platform-tools` on `Path`.
3. **Node.js** (needed for Appium).
4. **Appium and the driver:**
   ```bash
   npm install -g appium
   appium driver install uiautomator2
   appium driver list --installed
   ```
5. **An Android emulator** created in Android Studio (Device Manager).

### Check your setup (open a new terminal)

cmd:
```cmd
adb version
echo %ANDROID_HOME%
echo %JAVA_HOME%
```
Git Bash:
```bash
adb version
echo $ANDROID_HOME
echo $JAVA_HOME
```

## How to run

Use three terminals.

**Terminal 1: start the Appium server (keep it open)**
```bash
appium
```
Wait for the line saying it is listening on port 4723.

**Terminal 2: start the emulator and check it**
Start the virtual device from Android Studio, wait for the home screen, then:
```bash
adb devices
```
You should see `emulator-5554   device`.

**Terminal 3: run the tests**
```bash
cd appium-android-tests
mvn clean test
```
Run one class only:
```bash
mvn test -Dtest=SettingsAppTest
mvn test -Dtest=SettingsAppTest#settingsAppLaunches
mvn test -Dtest=SettingsAppTest
mvn test -Dtest=GestureDemoTest
```

## Capabilities used

```json
{
  "platformName": "Android",
  "appium:automationName": "UiAutomator2",
  "appium:deviceName": "Android Emulator",
  "appium:appPackage": "com.android.settings",
  "appium:appActivity": ".Settings"
}
```

Appium server address in the code: `http://127.0.0.1:4723/` (Appium 2 and later use base path `/`).

## Exploring the app with Appium Inspector

1. Start the Appium server and the emulator.
2. Open Appium Inspector. Set Remote Host `127.0.0.1`, Remote Port `4723`, Remote Path `/`.
3. Paste the capabilities JSON above into the JSON Representation box.
4. Click **Start Session**.
5. Click elements to read their `resource-id`, `content-desc`, `text` and `class`.

Locator preference: `accessibility id` or `resource-id` first, then XPath only when needed.

## What I learned

- How the pieces fit together: test code (Java client) → Appium server → UiAutomator2 → emulator.
- Starting a session with capabilities and quitting it in teardown.
- Finding elements with the Inspector and locating them with `AppiumBy`.
- Basic gestures: scrolling and swiping.

## Results

Fill in after your own run:

| Item | Result |
|---|---|
| Date run | |
| Emulator / Android version | |
| Tests run / passed / failed | |
| Notes | |

## Troubleshooting

| Problem | Fix |
|---|---|
| `adb` is not recognized | Add `platform-tools` to `Path` and open a new terminal. |
| Could not connect to server | Make sure `appium` is running on port 4723. |
| `adb devices` shows nothing or `offline` | Wait for the emulator to finish booting, then run `adb kill-server` and `adb start-server`. |
| Session not created / driver not found | Run `appium driver install uiautomator2`. |
| `JAVA_HOME` is wrong | Point it at the JDK folder, not the `bin` folder. Open a new terminal afterwards. |
| Element not found | Check the locator in Appium Inspector and wait for the element to appear. |

## Notes

- Appium runs only against your own emulator or device.
- Do not commit local paths, tokens or keys.
