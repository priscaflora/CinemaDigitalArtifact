# CinemaDigitalArtifact
University Assignment - Cinema Digital Artifact

Cinema Ticket Booking System

Description: A Java console application that allows customers to view movies and screenings, select seats, make payments, manage bookings and cancel bookings.

Requirements: Java JDK, JUnit standalone JAR is required to run automated tests.

Installation: Open the project folder in the terminal and compile using:
		cd "Digital Artifact - Assignment"
		javac -sourcepath . -d out cinema\CinemaDigitalArtifact.java
		javac -cp "out;junit-platform-console-standalone-1.14.2.jar" -d out test\*.java

Run: Execute:
	java -cp out cinema.CinemaDigitalArtifact
Tests:	java -jar junit-platform-console-standalone-1.14.2.jar execute --class-path out --scan-class-path
	
Alternatively use the Run button in VS Code

Usage: Follow the on-screen menu to navigate to the booking system. Booking records are stored in bookings.csv

GitHub: The project was maintained using GitHub for version control
	https://github.com/priscaflora/CinemaDigitalArtifact
