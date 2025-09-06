# MisInfo: Android Application to detect and analyze Misinformation


## Setup the project in Android studio.
*if you don't have Android studio please follow these steps to download it https://developer.android.com/studio*
1. Download the project code, preferably using `git clone https://gitlab.dev.peasec.de/misinfo/mis_info_app.git`.
2. In Android Studio, open project by selecting the misinfo directory.
3. If needed pen build.gradle and click Sync Now.
4. Open Device Manager and create a new device.
5. Click run and choose the created device to run the app on.

## Functionalities
This project explores the potential of designing an android app that works on detecting
misinformation on social media platforms. The App is rather a prototype software and does not 
implement all functionalities of a fully functional app. However, it does implement core 
functionalities, such as created a clear architecture, using Service and MediaProjection for creating
a Floating Window, and organize API calls.

## How does it work?
### Choose Screenshot as an input
<img src="example/misinfo_text_choose_input.png" height="400" alt=""/>

<img src="example/misinfo_test_floating_window_screen.png" height="400" alt=""/>

### Draw a Floating Window
<img src="example/misinfo_test_media_projection_request.png" height="400" alt=""/>

<img src="example/misinfo_test_draw_button.png" height="400" alt=""/>

### Take a screenshot
<img src="example/misinfo_test_screenshot_taken.png" height="400" alt=""/>
<img src="example/misinfo_test_screenshot_open_notification.png" height="400" alt=""/>

### Extract its content
<img src="example/misinfo_test_ocr_result.png" height="400" alt=""/>

### Analyze it
<img src="example/misinfo_test_misinfo_analysis.png" height="400" alt=""/>

### Find indicators
<img src="example/misinfo_test_indicators_result.png" height="400" alt=""/>

## License
This project is licensed under the terms of the GNU General Public License v3.0. For more information see [LICENSE](https://www.gnu.org/licenses/gpl-3.0.en.html#:~:text=The%20GNU%20General%20Public%20License%20is%20a%20free%2C,your%20freedom%20to%20share%20and%20change%20the%20works.?msclkid=3365a854a61111ec8ee07b51ef781a80) for the full terms.
