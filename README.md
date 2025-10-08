News Aggregator Web Application
This is a mini-project that demonstrates a simple news aggregator website built with Java and the Spring Boot framework. The application fetches the latest news from the NewsAPI, stores it in a MongoDB database, and displays it on a clean, responsive webpage.

Features
Fetches top headlines from the NewsAPI.

Saves articles to a MongoDB database to avoid duplicate entries.

Displays articles in a user-friendly grid layout.

Built with modern, industry-standard tools like Spring Boot and Maven.

Prerequisites
Before you can run this project, you need to have the following installed:

Java Development Kit (JDK) - Version 17 or later.

Apache Maven - To build the project.

MongoDB - The database must be installed and running on its default port (27017).

How to Run the Project
Clone the repository or download the source code.

Add your API Key:

Open the file src/main/resources/application.properties.

Replace YOUR_API_KEY_HERE with your personal key from newsapi.org.

Build the project using Maven:

Open a terminal or command prompt in the project's root directory.

Run the command:

mvn clean package

This will create a runnable .jar file in the target/ directory.

Run the application:

Execute the following command in your terminal:

java -jar target/news-aggregator-1.0-SNAPSHOT.jar

View the website:

Open your web browser and navigate to http://localhost:8080.mvn clean package