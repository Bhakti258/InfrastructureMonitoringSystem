# Infrastructure Monitoring System

A Java-based console application that simulates an Infrastructure Monitoring System for managing and monitoring multiple servers. The application allows users to add, monitor, search, remove, and generate reports for servers while tracking CPU, memory, disk usage, and server health.

---

## Features

- Add new servers with server name and IP address
- Monitor CPU, Memory, and Disk usage
- View all available servers
- Search a server by name
- Remove a server
- Display Infrastructure Dashboard
- Show server health status (Healthy, Warning, Critical)
- Generate monitoring reports in a text file
- Exception handling for file operations

---

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections (ArrayList)
- File Handling
- Exception Handling
- Random Class

---

## Project Structure

```
InfrastructureMonitoringSystem
│
├── src
│   ├── Main.java
│   └── Server.java
│
├── reports
│   └── monitoring_report.txt
│
└── README.md
```

---

## Menu Options

```
1. Add Server
2. Monitor All Servers
3. View All Servers
4. Search Server
5. Remove Server
6. Dashboard
7. Generate Report
8. Exit
```

---

## Dashboard

The dashboard displays:

- Total Servers
- Servers UP
- Servers DOWN
- Healthy Servers
- Warning Servers
- Critical Servers
- Average CPU Usage
- Average Memory Usage
- Average Disk Usage

---

## Report Generation

The application generates a monitoring report in:

```
reports/monitoring_report.txt
```

The report contains:

- Server Name
- IP Address
- CPU Usage
- Memory Usage
- Disk Usage
- Status
- Health

---

## Learning Outcomes

This project demonstrates:

- Java Fundamentals
- Object-Oriented Programming
- Collections Framework
- File Handling
- Exception Handling
- Console-based Application Development
- Basic Infrastructure Monitoring Concepts

---

## Future Enhancements

- Real-time server monitoring
- Multi-threaded monitoring
- Network connectivity check (Ping)
- Log management
- Email alerts
- Database integration
- GUI using JavaFX or Swing

---

## Author

**Bhakti Bombatkar**