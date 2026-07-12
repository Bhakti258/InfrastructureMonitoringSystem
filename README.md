# Infrastructure Monitoring System

This project is a Java-based console application that I developed to simulate an Infrastructure Monitoring System. It allows users to manage multiple servers, monitor their resource usage, check server health, and generate monitoring reports. The project helped me understand how basic infrastructure monitoring works in real-world IT environments.

---

## Features

- Add new servers with server name and IP address
- Monitor CPU, Memory, and Disk usage
- View all available servers
- Search a server by name
- Remove a server
- Display an Infrastructure Dashboard
- Check server health (Healthy, Warning, Critical)
- Generate monitoring reports in a text file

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

```text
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

1. Add Server
2. Monitor All Servers
3. View All Servers
4. Search Server
5. Remove Server
6. Dashboard
7. Generate Report
8. Exit

---

## Dashboard

The dashboard provides a quick summary of the infrastructure, including:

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

The application generates a report named:

```text
reports/monitoring_report.txt
```

The report contains:

- Server Name
- IP Address
- CPU Usage
- Memory Usage
- Disk Usage
- Server Status
- Health Status

---

## What I Learned

While developing this project, I learned:

- Applying Object-Oriented Programming concepts in Java
- Managing multiple objects using ArrayList
- Using Scanner for menu-driven applications
- Working with Java File Handling to generate reports
- Implementing health monitoring logic using conditions
- Building a complete console-based Java application

---

## Future Improvements

In the future, I would like to add:

- Real-time server monitoring
- Ping-based server availability check
- Database integration
- Email alerts for critical servers
- Graphical User Interface (GUI)
- Multi-threaded monitoring

---

## Author

**Bhakti Bombatkar**