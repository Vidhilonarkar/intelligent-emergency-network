# Intelligent Emergency Communication Network (IECN)

## Overview
The Intelligent Emergency Communication Network (IECN) is a Java-based simulation of a communication system for emergency services. It models how messages from ambulances, police stations, hospitals and fire brigades are prioritized, queued, processed and monitored during periods of high network traffic.

## Features
- Generation of simulated emergency messages from multiple services
- Priority-based message queuing
- Scheduling and processing of messages by urgency
- Network traffic monitoring
- Logging of system activity
- Export of results
- Frontend dashboard (in the `frontend/` folder)

## Technologies Used
- Java
- Maven
- Eclipse IDE
- Git and GitHub

## Project Structure
```
src/main/java
├── config       # Application settings
├── generator    # Creates simulated emergency messages
├── queue        # Priority queue for incoming messages
├── scheduler    # Decides processing order
├── processor    # Handles and processes messages
├── monitor      # Tracks network load and performance
├── logger       # Logging
├── exporter     # Exports results
├── model        # Data classes (messages, services)
├── main         # Entry point
└── main.controller
frontend/        # User interface
```

## Getting Started

### Prerequisites
- JDK (check the version in `pom.xml`)
- Maven

### Run
```bash
git clone https://github.com/Vidhilonarkar/intelligent-emergency-network.git
cd intelligent-emergency-network
mvn clean compile
mvn exec:java -Dexec.mainClass="main.Main"
```
Replace `main.Main` with the name of your actual main class.

## Project Status
🚧 Phase 1: Project setup completed. More features coming soon.

## Author
Vidhi Lonarkar
