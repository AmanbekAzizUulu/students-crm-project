# Разделение на два профиля

## 1. **Основной файл `application.yaml`** (общие настройки)

```yaml
# Общие настройки для ВСЕХ профилей
spring:
  mvc:
    static-path-pattern: /static/**
  web:
    resources:
      static-locations: classpath:/static/
      cache:
        period: 3600
  thymeleaf:
    prefix: classpath:/templates/
    suffix: .html
    mode: HTML
    encoding: UTF-8
    cache: false

server:
  port: 8080

logging:
  level:
    com.dandaev.edu: DEBUG

# Профиль по умолчанию (H2)
---
spring:
  config:
    activate:
      on-profile: dev

  datasource:
    url: jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
    driver-class-name: org.h2.Driver
    username: sa
    password:

  h2:
    console:
      enabled: true
      path: /h2-console
      settings:
        web-allow-others: false

  jpa:
    database-platform: org.hibernate.dialect.H2Dialect
    hibernate:
      ddl-auto: create-drop
    show-sql: true
    properties:
      hibernate:
        format_sql: true
        use_sql_comments: true
    defer-datasource-initialization: true

  sql:
    init:
      mode: always

  # Логирование для dev
logging:
  level:
    org.springframework.jdbc.core: DEBUG
    org.hibernate.SQL: DEBUG

# Профиль для PostgreSQL
---
spring:
  config:
    activate:
      on-profile: prod

  datasource:
    url: jdbc:postgresql://localhost:5432/student_db
    username: postgres
    password: your_password
    driver-class-name: org.postgresql.Driver

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQLDialect
        format_sql: true
        use_sql_comments: true

  # Отключаем H2 в prod
  h2:
    console:
      enabled: false

  sql:
    init:
      mode: always

  # Логирование для prod
logging:
  level:
    org.springframework.jdbc.core: INFO
    org.hibernate.SQL: INFO
```

## 2. **Альтернативно: отдельные файлы**

### `application.yaml` (только общие настройки)

```yaml
# Общие настройки
spring:
  mvc:
    static-path-pattern: /static/**
  web:
    resources:
      static-locations: classpath:/static/
      cache:
        period: 3600
  thymeleaf:
    prefix: classpath:/templates/
    suffix: .html
    mode: HTML
    encoding: UTF-8
    cache: false

server:
  port: 8080

# Профиль по умолчанию
spring:
  profiles:
    active: dev
```

### `application-dev.yaml` (H2)

```yaml
spring:
  datasource:
    url: jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
    driver-class-name: org.h2.Driver
    username: sa
    password:

  h2:
    console:
      enabled: true
      path: /h2-console
      settings:
        web-allow-others: false

  jpa:
    database-platform: org.hibernate.dialect.H2Dialect
    hibernate:
      ddl-auto: create-drop
    show-sql: true
    properties:
      hibernate:
        format_sql: true
        use_sql_comments: true
    defer-datasource-initialization: true

  sql:
    init:
      mode: always

logging:
  level:
    com.dandaev.edu: DEBUG
    org.springframework.jdbc.core: DEBUG
    org.hibernate.SQL: DEBUG
```

### `application-prod.yaml` (PostgreSQL)

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/student_db
    username: postgres
    password: your_password
    driver-class-name: org.postgresql.Driver

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQLDialect
        format_sql: true
        use_sql_comments: true

  h2:
    console:
      enabled: false

  sql:
    init:
      mode: always

logging:
  level:
    com.dandaev.edu: DEBUG
    org.springframework.jdbc.core: INFO
    org.hibernate.SQL: INFO
```

## 🚀 **Как переключаться между профилями:**

### **1. Через командную строку:**

```bash
# H2 (по умолчанию или явно)
mvn spring-boot:run
# или
mvn spring-boot:run -Dspring-boot.run.arguments=--spring.profiles.active=dev

# PostgreSQL
mvn spring-boot:run -Dspring-boot.run.arguments=--spring.profiles.active=prod
```

### **2. Через переменные окружения:**

```bash
# Windows
set SPRING_PROFILES_ACTIVE=prod
mvn spring-boot:run

# Linux/Mac
export SPRING_PROFILES_ACTIVE=prod
mvn spring-boot:run
```

### **3. В VS Code (launch.json):**

```json
{
    "configurations": [
        {
            "type": "java",
            "name": "Launch with H2 (dev)",
            "request": "launch",
            "mainClass": "com.dandaev.edu.App",
            "projectName": "student-management-system",
            "args": "--spring.profiles.active=dev"
        },
        {
            "type": "java",
            "name": "Launch with PostgreSQL (prod)",
            "request": "launch",
            "mainClass": "com.dandaev.edu.App",
            "projectName": "student-management-system",
            "args": "--spring.profiles.active=prod"
        }
    ]
}
```

### **4. В IntelliJ IDEA:**

- Run → Edit Configurations
- Добавьте в "Program arguments": `--spring.profiles.active=prod`

## 🔍 **Проверка активного профиля:**

Добавьте контроллер для проверки:

```java
@RestController
public class ProfileController {

    @Value("${spring.profiles.active:unknown}")
    private String activeProfile;

    @GetMapping("/profile")
    public String getActiveProfile() {
        return "Active profile: " + activeProfile +
               " | Database: " + (activeProfile.equals("prod") ? "PostgreSQL" : "H2");
    }

    @GetMapping("/profile/db")
    public String getDatabaseInfo() {
        if (activeProfile.equals("prod")) {
            return "Using: PostgreSQL";
        } else {
            return "Using: H2 In-Memory Database | H2 Console: http://localhost:8080/h2-console";
        }
    }
}
```

## 🎯 **Быстрые команды для тестирования:**

```bash
# Быстро проверить H2
mvn spring-boot:run
# Откройте: http://localhost:8080/profile

# Быстро проверить PostgreSQL
mvn spring-boot:run -Dspring-boot.run.arguments=--spring.profiles.active=prod
# Откройте: http://localhost:8080/profile
```

**Рекомендую использовать вариант с одним файлом и профилями** - всё в одном месте и легко переключаться! 🚀
