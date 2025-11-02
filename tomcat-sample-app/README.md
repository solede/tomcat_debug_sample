# Tomcat Sample Application

This is a sample web application built using Java Servlets and JSP, designed to run on Apache Tomcat.

## Project Structure

```
tomcat-sample-app
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── AppServlet.java
│   │   ├── resources
│   │   │   └── application.properties
│   │   └── webapp
│   │       ├── WEB-INF
│   │       │   └── web.xml
│   │       └── index.jsp
│   └── test
│       └── java
│           └── com
│               └── example
│                   └── AppServletTest.java
├── pom.xml
├── .vscode
│   ├── launch.json
│   └── settings.json
└── README.md
```

## Setup Instructions

1. **Prerequisites**
   - Java Development Kit (JDK) installed.
   - Apache Tomcat server installed.
   - Maven installed for dependency management.

2. **Clone the Repository**
   ```bash
   git clone <repository-url>
   cd tomcat-sample-app
   ```

3. **Build the Project**
   Use Maven to build the project:
   ```bash
   mvn clean install
   ```

4. **Deploy to Tomcat**
   - Copy the generated WAR file from the `target` directory to the `webapps` directory of your Tomcat installation.
   - Start the Tomcat server.

5. **Access the Application**
   Open a web browser and navigate to:
   ```
   http://localhost:8080/tomcat-sample-app
   ```

## Features

- A simple servlet (`AppServlet`) that handles HTTP GET requests.
- A JSP page (`index.jsp`) that displays the home page.
- Configuration properties for the application in `application.properties`.
- Unit tests for the servlet using JUnit.

## License

This project is licensed under the MIT License. See the LICENSE file for more details.