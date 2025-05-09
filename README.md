# CS 221 Finals Project – Team Elites

Welcome to VolunTally, our final project for CS 221. This is a Java-based client-server system designed to manage volunteer registrations and community service projects for an organization.

## What the System Does

- Volunteers can register, log in and join services
- Admin manage volunteers, coordinators and services
- Coordinators handles the completion reports
- It uses MySQL for data storage and JSON in storing activity logs

## Tools and Technologies

- Java (JDK 23.0.2) - Oracle JDK with SDK language level set to default
- JavaSwing - For the modern GUI interface
-  MySQL - Database via WAMP/phpMyAdmin or MySQLWorkbench
- JDBC - Java Database Connectivity for SQL access
- JSON - For storing the activity logs
- Gson(v.2.13.1) - For JSON parsing (added via Project Structure --> Libraries --> Maven: com.google.code.gson:gson:2.13.1)
- GitLab - For version control and collaboration

## How to Run the System

1. Start WAMP server to use phpMyAdmin or open MySQL Workbench.
2. Import the TeamElites.sql into your MySQL instance to generate the required database and tables name it "voluntally".
3. In the Java code, ensure the JDBC, URL, username, and password match your local MySQL configuration.
4. Run the 'VoluntallyServer.java' from the src folder.
5. Then run the 'VolunTallyClient.java.

## Team Members

- ERESE, Zeus Marc C.
- MARRON, Arvin Laurent L.
- MATULAY, Audrey A.
- PADUA, Niña Aida B.
- PARAYNO, Hannah P.
- ROLLON, Jasmine S.
- TAY-OG, Maurice Agaid O.

## Thank You

We sincerely hope that VolunTally doesn't just serve as a system, but also as an inspiration. Whether you're a developer, a student, or a community leader, we believe the logic and values behind this project can be useful in real-life scenarios—encouraging service, fostering empathy, and supporting organized community efforts.

Feel free to use, adapt, or build upon our work.
Let’s keep coding with purpose!

 


