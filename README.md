# The Internet - Selenium Web Automation (Final Project)

Software Testing final project - Badr University in Assiut, School of Artificial Intelligence & Data Management.

## Website under test
**The Internet** - https://the-internet.herokuapp.com
(a practice website for UI automation; no real data or transactions are used).

## Tools
Java 17+, Selenium WebDriver 4.54.0, JUnit 5.14.5, Maven, Eclipse / IntelliJ, Git & GitHub, Google Chrome.

## Setup
1. Install JDK 17 or later and Google Chrome.
2. Clone the repository:
   `git clone https://github.com/yahya1313/the-internet-selenium.git`
3. Open it as a **Maven project** (Eclipse: File > Import > Existing Maven Projects).
4. Update Maven dependencies (Eclipse: Maven > Update Project, IntelliJ: Reload project).

## How to run the tests
- Single class: right-click the test class > Run As > JUnit Test.
- Full suite: right-click `src/test/java` > Run As > JUnit Test.
- Or from the terminal: `mvn test`

## Team members and assigned features
| Member | Page / Feature | Test class | Branch |
|---|---|---|---|
| Yahya | Form Authentication (Login) - /login | `LoginTests` | `feature/yahya-login` |
| Mohamed | Checkboxes - /checkboxes | `CheckboxesTests` | `feature/<Mohamed>-checkboxes` |
| Yusuf | Dropdown - /dropdown | `DropdownTests` | `feature/<Yusuf>-dropdown` |
| Younes  | JavaScript Alerts - /javascript_alerts | `AlertsTests` | `feature/<Younes>-alerts` |
| Hamdoon | File Upload - /upload | `FileUploadTests` | `feature/<Hamdoon>-upload` |

## Git workflow
Each member works on a separate `feature/member-name-page-name` branch, opens a Pull Request into `main`, and a teammate reviews and merges it. Nobody pushes directly to `main`.
