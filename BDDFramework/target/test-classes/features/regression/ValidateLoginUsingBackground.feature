Feature: to validate Login functionality in AdactinHotelApp

Background:

Given user starts "chrome" browser
And user launch app using url "https://adactinhotelapp.com/"

Scenario: To validate Login using valid username and valid password

When user enters text "Aaquib123" in textbox using xpath "//input[@name='username']"
And user enters text "Aaquib12@" in textbox using xpath "//input[@name='password']"
And user click button using xpath "//input[@name='login']"
Then user validates title to be "Adactin.com - Search Hotel"

Scenario: To validate Login using valid username and Invalid password

When user enters text "Aaquib123" in textbox using xpath "//input[@name='username']"
And user enters text "Aaquib125" in textbox using xpath "//input[@name='password']"
And user click button using xpath "//input[@name='login']"
Then user validates title to be "Adactin.com - Hotel Reservation System"

Scenario: To validate Login using Invalid username and valid password

When user enters text "Aaquib124" in textbox using xpath "//input[@name='username']"
And user enters text "Aaquib12@" in textbox using xpath "//input[@name='password']"
And user click button using xpath "//input[@name='login']"
Then user validates title to be "Adactin.com - Hotel Reservation System"

Scenario: To validate Login using Invalid username and Invalid password

When user enters text "Aaquib129" in textbox using xpath "//input[@name='username']"
And user enters text "Aaquib124" in textbox using xpath "//input[@name='password']"
And user click button using xpath "//input[@name='login']"
Then user validates title to be "Adactin.com - Hotel Reservation System"