
# Campus Service & Resource Management System (CSRMS)

## Project Overview

The Campus Service & Resource Management System (CSRMS) is a Java-based application developed as part of the COMP 212 – Object-Oriented Programming course at the University of Nicosia.

The system is designed to manage university service requests through a structured application, allowing users to submit, track, search, and manage different types of campus requests.

## Main Features

- **Room Booking:** Submit and manage room booking requests, including room availability and booking conflict validation.
- **Equipment Loan:** Submit and manage requests for borrowing university equipment.
- **Technical Support:** Submit technical support requests and track their status.
- **Request Management:** Create, search, display, update, and cancel service requests.
- **Status Tracking:** Manage request statuses throughout the request lifecycle.
- **Graphical User Interface:** Interactive desktop dashboard developed using Java Swing.

## Object-Oriented Programming Concepts

The project demonstrates the following Java OOP concepts:

- Classes and Objects
- Encapsulation
- Inheritance
- Abstract Classes and Methods
- Interfaces
- Method Overriding and Overloading
- Polymorphism
- Inner Classes

## Technologies Used

- Java
- Java Swing (GUI)
- Eclipse IDE

## Application Structure

The system consists of three main request types:

1. RoomBookingRequest
2. EquipmentLoanRequest
3. TechnicalSupportRequest

These request types inherit from the abstract `ServiceRequest` class and are managed through the `RequestManager` class.

## User Interface

The application includes a graphical dashboard that allows users to interact with the request management system, view requests, search for specific records, and manage request statuses.
### Dashboard

![CSRMS Dashboard](CSRMS-Dashboard.png)

## Academic Project

**Course:** COMP 212 – Object-Oriented Programming  
**Project:** Campus Service & Resource Management System (CSRMS)
