# Java Full Stack Contact Form

## 📌 About the Project
Java Full Stack Contact Form is a responsive web application developed as part of the **Java Full Stack Web Development Internship – Task 1**.

The project includes a modern landing page with a contact form built using HTML and CSS, connected to a Java Spring Boot backend. It collects user information and processes form submissions through a REST API.

## 🚀 Features
- Modern and responsive landing page.
- Contact form with Name, Email, and Message fields.
- Form submission using HTTP POST requests.
- Java Spring Boot REST API integration.
- Backend validation of user input.
- Displays submitted information in the backend console.
- Success and error messages.

## 🛠️ Technologies Used
- HTML5
- CSS3
- Java
- Spring Boot
- Maven
- REST API

## 📂 Project Structure
```text
java-fullstack-contact-form/
├── frontend/
│   ├── index.html
│   └── style.css
├── backend/
│   ├── pom.xml
│   └── src/
│       └── main/
│           ├── java/com/example/contactform/
│           │   ├── ContactFormApplication.java
│           │   └── ContactController.java
│           └── resources/
│               └── application.properties
└── README.md
```

## ⚙️ How to Run the Project

### 1. Clone the Repository
```bash
git clone https://github.com/EpariDeepika/java-fullstack-contact-form.git
```

### 2. Run the Backend
- Open the backend folder in IntelliJ IDEA.
- Run `ContactFormApplication.java`.
- The Spring Boot server starts at `http://localhost:8080`.

### 3. Run the Frontend
- Open `frontend/index.html` in your browser.
- Enter your name, email, and message.
- Click the Send Message button.
- Check the backend console to see the submitted information.

## 🎯 Learning Outcomes
- Understanding frontend and backend integration.
- Learning how to build REST APIs using Spring Boot.
- Handling HTML form submissions.
- Understanding HTTP POST requests.
- Learning basic full-stack web development.

## 👨‍💻 Internship Details
**Program:** Java Full Stack Web Development Internship

**Task:** Task 1 – Contact Form with Spring Boot Backend

## 📄 License
This project is created for educational and internship purposes.
