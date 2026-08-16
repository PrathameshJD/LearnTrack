# LearnTrack - Setup Instructions

## 1. Java Development Kit

LearnTrack is developed using **Java 17**.

The Java Development Kit (JDK) provides the tools required to develop, compile, and run Java applications.

The project was developed and tested using:

    Java 17

To verify the installed Java version, open a terminal and run:

    java -version

To verify the Java compiler, run:

    javac -version

Both commands should show a Java 17 version or a compatible newer version.

---

## 2. Project Setup

Clone the repository using Git:

    git clone <YOUR_GITHUB_REPOSITORY_URL>

Navigate to the project directory:

    cd LearnTrack

The project can then be opened in IntelliJ IDEA or another Java IDE.

---

## 3. Configure Java in IntelliJ IDEA

1. Open the LearnTrack project in IntelliJ IDEA.
2. Open the Project Structure settings.
3. Select JDK 17 as the Project SDK.
4. Make sure the source directory contains the `com.jadi.learntrack` package.
5. Open:

   src/com/jadi/learntrack/ui/Main.java

6. Run the `Main` class.

---

## 4. Hello World Verification

Before running LearnTrack, a simple Hello World program can be used to verify that Java is installed and working correctly.

Create a file named:

    HelloWorld.java

Add the following code:

    public class HelloWorld {

        public static void main(String[] args) {

            System.out.println("Hello, World!");

        }
    }

Compile the program using:

    javac HelloWorld.java

Run the compiled program using:

    java HelloWorld

Expected output:

    Hello, World!

This confirms that the Java compiler and Java runtime are working correctly.

---

## 5. Running LearnTrack

### Using IntelliJ IDEA

Open:

    src/com/jadi/learntrack/ui/Main.java

Right-click the `Main` class and select:

    Run 'Main.main()'

The application should display the LearnTrack main menu:

    =================================
              LEARNTRACK
    =================================
    1. Student Management
    2. Course Management
    3. Enrollment Management
    0. Exit

    Enter your choice:

---

## 6. Running from the Terminal

From the root directory of the project, compile the Java source files:

    javac -d out $(find src -name "*.java")

Then run the application:

    java -cp out com.jadi.learntrack.ui.Main

The LearnTrack console application will start.

---

## 7. Screenshots


### Hello World Output

The following screenshot shows the successful compilation and execution of the Hello World program.

![Hello World Output](images/hello-world.png)

### LearnTrack Application

The following screenshot shows the LearnTrack application running successfully.

![LearnTrack Main Menu](images/LearnTrack.png)

---

## 8. Requirements

The project requires:

- JDK 17 or later
- IntelliJ IDEA or another Java IDE (optional)
- Git (for cloning and submitting the repository)

No external database or third-party Java library is required.