# OrangeHRM Selenium Automation Project

Hey there! This project contains automated tests for the OrangeHRM application. We're using Selenium and TestNG to make sure everything works smoothly.  Here's how you can run the tests and check the results.

## Running the Tests (It's Easy!)

We're using Maven to manage the project, so running the tests is pretty straightforward:

1.  **Open your Terminal:**  Fire up your command prompt or terminal.
2.  **Go to the Project Folder:** Navigate to where you've saved the project.  The command looks something like this:

    ```bash
    cd   C:\Users\hitesh\IdeaProjects\AutomtionOrangeHRM
    ```

3.  **Run the Tests:** Now, just type this command and press Enter:

    ```bash
    mvn test
    ```

    Maven will take care of everything – compiling the code, running the tests, and generating the reports.  You'll see the progress in the terminal.

## Checking the Test Results (Did Everything Pass?)

After the tests finish, you'll want to see the results, right? TestNG creates some nice reports for us, which you can find in the `target/surefire-reports/` folder.

### The Emailable Report (emailable-report.html)

This report is formatted a bit like an email, making it easy to share with your team.

*   **Where to Find It:**

    ```
    target/surefire-reports/emailable-report.html
    ```

*   **How to Open It:** Same as the main report – double-click or open with a browser.

**Quick Tip for Mac/Linux:** You can often open the emailable report directly from the terminal with this command:

```bash
open target/surefire-reports/emailable-report.html