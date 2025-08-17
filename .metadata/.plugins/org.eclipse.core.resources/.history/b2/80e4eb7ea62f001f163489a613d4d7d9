Feature: to validate Login functionality in AdactinHotelApp

Scenario: To validate Login using valid username and valid password

Given user starts "chrome" browser
And user launch app using url "https://adactinhotelapp.com/"
When user enters text "Aaquib123" in textbox using xpath "//input[@name='username']"
And user enters text "Aaquib12@" in textbox using xpath "//input[@name='password']"
And user click button using xpath "//input[@name='login']"
Then user validates title to be "Adactin.com - Search Hotel"