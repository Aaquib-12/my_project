Feature: To validate Registration Functionality

Scenario: To validate registration using valid test data

Given user starts "chrome" browser
And user launch app using url "https://adactinhotelapp.com/"
When user click link using xpath "//a[text()='New User Register Here']"
Then user validates title to be "Adactin.com - New User Registration"
When user enters text "Aaquib129" in textbox using xpath "//input[@name='username']"
And user enters text "Aaquib12@" in textbox using xpath "//input[@name='password']"
And user enters text "Aaquib12@" in textbox using xpath "//input[@name='re_password']"
And user enters text "Aaquib Sheikh" in textbox using xpath "//input[@name='full_name']"
And user enters text "aaqibsh123@gmail.com" in textbox using xpath "//input[@name='email_add']"
And user enters text "malaxis" in textbox using xpath "//input[@name='captcha']"


@wip2106 

Scenario: To validate registration using valid test data and DataTable

Given user starts "chrome" browser
And user launch app using url "https://adactinhotelapp.com/"
When user click link using xpath "//a[text()='New User Register Here']"
Then user validates title to be "Adactin.com - New User Registration"
When user enter details in Registration form
| username | password | confirm password | full name | email address | capcha|
| Aaquib456 | Aaquib12| Aaquib12 | Aaquib Sheikh | aaqibsh@gmail.com | hello|