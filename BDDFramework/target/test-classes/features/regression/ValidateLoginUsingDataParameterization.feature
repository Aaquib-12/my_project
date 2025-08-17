Feature: to validate Login functionality in AdactinHotelApp

Scenario Outline: To validate Login using valid username and valid password

Given user starts "chrome" browser
And user launch app using url "https://adactinhotelapp.com/"
When user enters text '<username>' in textbox using xpath "//input[@name='username']"
And user enters text '<password>' in textbox using xpath "//input[@name='password']"
And user click button using xpath "//input[@name='login']"
Then user validates title to be '<expTitle>'

Examples:

| username | password | expTitle |
| Aaquib123| Aaquib12@| Adactin.com - Search Hotel| 
| Aaquib123| Aaquib125| Adactin.com - Hotel Reservation System|
| Aaquib128| Aaquib12@| Adactin.com - Hotel Reservation System|
| Aquib123| Aaquib129 | Adactin.com - Hotel Reservation System|