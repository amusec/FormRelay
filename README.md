
# FormRelay

FormRelay is a Spring Boot-based form submission service that enables websites to receive form submissions directly via email without building a dedicated form-handling backend.

It provides JWT authentication, API key management, dynamic form processing, and automated HTML email delivery.

## Features

- User registration and authentication
- JWT-based stateless authentication
- Multiple API keys per user
- Application-specific API keys
- Dynamic form submission handling
- Automated HTML email delivery
- Custom email subjects
- PostgreSQL database integration
- Environment-based configuration
- RESTful API architecture

## Tech Stack

| Technology | Purpose |
|------------|---------|
| Java | Programming language |
| Spring Boot | Backend framework |
| Spring Security | Authentication and authorization |
| JWT | Stateless authentication |
| Spring Data JPA | Database operations |
| PostgreSQL | Database |
| JavaMailSender | Email delivery |
| Hibernate | ORM |

## Architecture

```text
External Website
       |
       v
FormRelay REST API
       |
       v
API Key Validation
       |
       v
Dynamic Form Processing
       |
       v
HTML Email Generation
       |
       v
SMTP Server
       |
       v
Recipient Inbox
```

## API Endpoints

### Authentication

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/register` | Register a new user |
| POST | `/login` | Authenticate and receive JWT |

### API Key Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/keys` | Generate a new API key |
| GET | `/api/keys` | Retrieve user API keys |
| DELETE | `/api/keys/{apiKeyHash}` | Delete an API key |

API key management endpoints require JWT authentication.

```http
Authorization: Bearer YOUR_JWT_TOKEN
```

### Form Submission

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/submit` | Process form data and deliver an email |

## Example HTML Integration

Integrate FormRelay into any HTML website:

```html
<form action="http://localhost:8080/submit" method="POST">

    <input type="hidden" name="api"
           value="YOUR_API_KEY">

    <input type="hidden" name="subject"
           value="New Contact Form Submission">

    <input type="text" name="name"
           placeholder="Your Name" required>

    <input type="email" name="email"
           placeholder="Your Email" required>

    <textarea name="message"
              placeholder="Your Message"></textarea>

    <button type="submit">Send Message</button>

</form>
```

FormRelay processes the submitted fields and delivers them as a formatted HTML email to the registered recipient.

## Getting Started

### Prerequisites

- Java JDK compatible with the project
- Maven
- PostgreSQL
- SMTP account
- Git

### 1. Clone the Repository

```bash
git clone YOUR_REPOSITORY_URL
cd FormRelay
```

### 2. Create the Database

```sql
CREATE DATABASE formrelay;
```

### 3. Configure Environment Variables

Create a `.env` file in the project root.

```env
DB_URL=jdbc:postgresql://localhost:5432/formrelay
DB_USERNAME=postgres
DB_PASSWORD=your_database_password

JWT_SECRET=your_secure_jwt_secret

MAIL_HOST=smtp.titan.email
MAIL_PORT=587
MAIL_USERNAME=your_email_address
MAIL_PASSWORD=your_email_password
```

Ensure the following configuration is present in
`application.properties` when using a `.env` file:

```properties
spring.config.import=optional:file:.env[.properties]
```

Use a cryptographically secure JWT secret suitable
for the configured signing algorithm.

Never commit your `.env` file or credentials to Git.

### 4. Run the Application

```bash
mvn spring-boot:run
```

The application will be available at:

```text
http://localhost:8080
```

## How It Works

1. Register a FormRelay account.
2. Authenticate to obtain a JWT.
3. Generate an API key for your website.
4. Include the API key in your HTML form.
5. Submit form data to the FormRelay API.
6. FormRelay validates the API key.
7. FormRelay generates and delivers an HTML email.

## Security

- BCrypt password hashing
- JWT-based authentication
- Protected API key management endpoints
- Environment-based credential management
- SMTP communication using STARTTLS

## Future Enhancements

- Rate limiting
- CAPTCHA integration
- Spam detection
- Email delivery logs
- Submission history
- Custom email templates
- Webhook integration
- Analytics dashboard
- Redis caching
- Asynchronous email processing
- Docker support

## Project Status

Under active development.

## 50 Days of Spring Boot

FormRelay is part of the **50 Days, 50 Spring Boot Projects** challenge, focused on building practical backend applications and exploring real-world software engineering concepts.

## Author

**Vivek Kumar**

Java | Spring Boot | Backend Development
