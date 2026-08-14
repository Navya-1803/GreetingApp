# Greeting App

A Spring Boot REST API application developed incrementally through multiple Use Cases (UC1–UC8). Each use case is implemented in a separate Git branch to demonstrate the progressive development of the application.

## Project Overview

The Greeting App provides REST APIs for creating, retrieving, updating, and deleting greeting messages.

The project follows a layered architecture:

Controller -> Service -> Repository

## Branch Structure

| Branch | Description |
|---|---|
| `main` | Default/main branch of the repository |
| `develop` | Contains the initial Spring Boot project structure |
| `feature/UC1-HTTPMethods` | Implements GreetingController with different HTTP methods |
| `feature/UC2-ServiceLayer` | Introduces the Service layer and returns "Hello World" |
| `feature/UC3-GreetingMessage` | Adds personalized greetings using first name and/or last name |
| `feature/UC4-SaveMessage` | Adds Repository functionality to save greeting messages |
| `feature/UC5-FindGreeting` | Adds functionality to find a greeting message by ID |
| `feature/UC6-AllGreetings` | Adds functionality to retrieve all greeting messages |
| `feature/UC7-EditMessage` | Adds functionality to edit an existing greeting message |
| `feature/UC8-DeleteMessage` | Adds functionality to delete a greeting message |

