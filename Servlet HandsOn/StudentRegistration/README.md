# Student Registration Portal | Java Servlets

A simple web application developed using Java Servlets to practice HTML form handling, HTTP POST requests, and dynamic response generation.

## Technologies Used

- Java
- Jakarta Servlets
- HTML & CSS
- Apache Tomcat 10.1
- Eclipse IDE

## Features

- Student registration using an HTML form
- Course selection using a dropdown
- Multiple add-on selections using checkboxes
- Dynamic course fee calculation
- Displays student details and total fees

## Concepts Practiced

- `doPost()` method
- `HttpServletRequest` and `HttpServletResponse`
- `request.getParameter()`
- `request.getParameterValues()`
- `PrintWriter` for generating HTML responses
- `@WebServlet` annotation

## Fee Structure

| Course          | Fee     |
| --------------- | ------- |
| Java            | ₹7,000  |
| Python          | ₹5,000  |
| Web Development | ₹11,000 |
| Data Structures | ₹9,000  |

### Additional Services

- Lab Access: ₹500
- Study Material: ₹300

## How It Works

1. Student enters their name.
2. Selects a course and optional services.
3. Submits the registration form.
4. Servlet processes the submitted details.
5. Displays the registration summary and total fee.
