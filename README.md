# 🎯 Доступные эндпоинты

## 🟩 GET запросы

- `GET /api/v1/students`
- `GET /api/v1/students/{id}`
- `GET /api/v1/students/email/{email}`
- `GET /api/v1/students/count`
- `GET /api/v1/students/search/firstname/{firstName}`
- `GET /api/v1/students/search/lastname/{lastName}`
- `GET /api/v1/students/age/{age}`
- `GET /api/v1/students/age/between/{minAge}/{maxAge}`
- `GET /api/v1/students/health`
- `GET /api/v1/students/statistics`

## 🟨 POST запросы

- `POST /api/v1/students`
- `POST /api/v1/students/batch`

## 🟦 PUT запросы

- `PUT /api/v1/students/{id}`
- `PUT /api/v1/students/{id}/email`

## 🟧 PATCH запросы

- `PATCH /api/v1/students/{id}/firstname`
- `PATCH /api/v1/students/{id}/lastname`

## 🟥 DELETE запросы

- `DELETE /api/v1/students/{id}`
- `DELETE /api/v1/students/email/{email}`
- `DELETE /api/v1/students`

---

Вот несколько способов тестирования всех типов HTTP запросов:

## 1. **VS Code REST Client** (рекомендуется)

Создайте файл `test-requests.http`:

```http
### ========== GET ЗАПРОСЫ ==========

### Получить всех студентов
GET http://localhost:8080/api/v1/students

### Получить студента по ID
GET http://localhost:8080/api/v1/students/1

### Получить студента по email
GET http://localhost:8080/api/v1/students/email/aibek.dandaev@example.com

### Поиск по имени
GET http://localhost:8080/api/v1/students/search/firstname/Айбек

### Поиск по фамилии
GET http://localhost:8080/api/v1/students/search/lastname/Дандаев

### Студенты по возрасту
GET http://localhost:8080/api/v1/students/age/25

### Студенты по диапазону возрастов
GET http://localhost:8080/api/v1/students/age/between/20/25

### Статистика
GET http://localhost:8080/api/v1/students/statistics

### Количество студентов
GET http://localhost:8080/api/v1/students/count

### ========== POST ЗАПРОСЫ ==========

### Создать нового студента
POST http://localhost:8080/api/v1/students
Content-Type: application/json

{
  "firstName": "Тестовый",
  "lastName": "Студент",
  "email": "test.student@example.com",
  "dateOfBirth": "2000-01-01",
  "age": 24
}

### Создать несколько студентов (batch)
POST http://localhost:8080/api/v1/students/batch
Content-Type: application/json

[
  {
    "firstName": "Иван",
    "lastName": "Иванов",
    "email": "ivan.ivanov@example.com",
    "dateOfBirth": "1999-05-15",
    "age": 25
  },
  {
    "firstName": "Мария",
    "lastName": "Петрова",
    "email": "maria.petrova@example.com",
    "dateOfBirth": "2001-08-20",
    "age": 23
  }
]

### ========== PUT ЗАПРОСЫ ==========

### Полное обновление студента
PUT http://localhost:8080/api/v1/students/1
Content-Type: application/json

{
  "firstName": "Айбек",
  "lastName": "Дандаев",
  "email": "aibek.updated@example.com",
  "dateOfBirth": "1998-10-02",
  "age": 26
}

### Обновление только email
PUT http://localhost:8080/api/v1/students/1/email
Content-Type: text/plain

"aibek.newemail@example.com"

### ========== PATCH ЗАПРОСЫ ==========

### Обновление только имени
PATCH http://localhost:8080/api/v1/students/1/firstname
Content-Type: text/plain

"НовоеИмя"

### Обновление только фамилии
PATCH http://localhost:8080/api/v1/students/1/lastname
Content-Type: text/plain

"НоваяФамилия"

### ========== DELETE ЗАПРОСЫ ==========

### Удалить студента по ID
DELETE http://localhost:8080/api/v1/students/50

### Удалить студента по email
DELETE http://localhost:8080/api/v1/students/email/test.student@example.com

### Удалить всех студентов (осторожно!)
DELETE http://localhost:8080/api/v1/students
```

## 2. **Postman** (GUI вариант)

### Коллекция для импорта

```json
{
  "info": {
    "name": "Student Management API",
    "description": "Полный набор запросов для тестирования Student API",
    "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
  },
  "item": [
    {
      "name": "GET Запросы",
      "item": [
        {
          "name": "Получить всех студентов",
          "request": {
            "method": "GET",
            "header": [],
            "url": {
              "raw": "http://localhost:8080/api/v1/students",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "v1", "students"]
            }
          }
        },
        {
          "name": "Получить студента по ID",
          "request": {
            "method": "GET",
            "header": [],
            "url": {
              "raw": "http://localhost:8080/api/v1/students/1",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "v1", "students", "1"]
            }
          }
        },
        {
          "name": "Получить студента по email",
          "request": {
            "method": "GET",
            "header": [],
            "url": {
              "raw": "http://localhost:8080/api/v1/students/email/aibek.dandaev@example.com",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "v1", "students", "email", "aibek.dandaev@example.com"]
            }
          }
        },
        {
          "name": "Поиск по имени",
          "request": {
            "method": "GET",
            "header": [],
            "url": {
              "raw": "http://localhost:8080/api/v1/students/search/firstname/Айбек",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "v1", "students", "search", "firstname", "Айбек"]
            }
          }
        },
        {
          "name": "Поиск по фамилии",
          "request": {
            "method": "GET",
            "header": [],
            "url": {
              "raw": "http://localhost:8080/api/v1/students/search/lastname/Дандаев",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "v1", "students", "search", "lastname", "Дандаев"]
            }
          }
        },
        {
          "name": "Студенты по возрасту",
          "request": {
            "method": "GET",
            "header": [],
            "url": {
              "raw": "http://localhost:8080/api/v1/students/age/25",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "v1", "students", "age", "25"]
            }
          }
        },
        {
          "name": "Студенты по диапазону возрастов",
          "request": {
            "method": "GET",
            "header": [],
            "url": {
              "raw": "http://localhost:8080/api/v1/students/age/between/20/25",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "v1", "students", "age", "between", "20", "25"]
            }
          }
        },
        {
          "name": "Статистика",
          "request": {
            "method": "GET",
            "header": [],
            "url": {
              "raw": "http://localhost:8080/api/v1/students/statistics",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "v1", "students", "statistics"]
            }
          }
        },
        {
          "name": "Количество студентов",
          "request": {
            "method": "GET",
            "header": [],
            "url": {
              "raw": "http://localhost:8080/api/v1/students/count",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "v1", "students", "count"]
            }
          }
        }
      ]
    },
    {
      "name": "POST Запросы",
      "item": [
        {
          "name": "Создать нового студента",
          "request": {
            "method": "POST",
            "header": [
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"firstName\": \"Тестовый\",\n  \"lastName\": \"Студент\",\n  \"email\": \"test.student@example.com\",\n  \"dateOfBirth\": \"2000-01-01\",\n  \"age\": 24\n}"
            },
            "url": {
              "raw": "http://localhost:8080/api/v1/students",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "v1", "students"]
            }
          }
        },
        {
          "name": "Создать несколько студентов (batch)",
          "request": {
            "method": "POST",
            "header": [
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "[\n  {\n    \"firstName\": \"Иван\",\n    \"lastName\": \"Иванов\",\n    \"email\": \"ivan.ivanov@example.com\",\n    \"dateOfBirth\": \"1999-05-15\",\n    \"age\": 25\n  },\n  {\n    \"firstName\": \"Мария\",\n    \"lastName\": \"Петрова\",\n    \"email\": \"maria.petrova@example.com\",\n    \"dateOfBirth\": \"2001-08-20\",\n    \"age\": 23\n  }\n]"
            },
            "url": {
              "raw": "http://localhost:8080/api/v1/students/batch",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "v1", "students", "batch"]
            }
          }
        }
      ]
    },
    {
      "name": "PUT Запросы",
      "item": [
        {
          "name": "Полное обновление студента",
          "request": {
            "method": "PUT",
            "header": [
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"firstName\": \"Айбек\",\n  \"lastName\": \"Дандаев\",\n  \"email\": \"aibek.updated@example.com\",\n  \"dateOfBirth\": \"1998-10-02\",\n  \"age\": 26\n}"
            },
            "url": {
              "raw": "http://localhost:8080/api/v1/students/1",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "v1", "students", "1"]
            }
          }
        },
        {
          "name": "Обновление только email",
          "request": {
            "method": "PUT",
            "header": [
              {
                "key": "Content-Type",
                "value": "text/plain"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "\"aibek.newemail@example.com\""
            },
            "url": {
              "raw": "http://localhost:8080/api/v1/students/1/email",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "v1", "students", "1", "email"]
            }
          }
        }
      ]
    },
    {
      "name": "PATCH Запросы",
      "item": [
        {
          "name": "Обновление только имени",
          "request": {
            "method": "PATCH",
            "header": [
              {
                "key": "Content-Type",
                "value": "text/plain"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "\"НовоеИмя\""
            },
            "url": {
              "raw": "http://localhost:8080/api/v1/students/1/firstname",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "v1", "students", "1", "firstname"]
            }
          }
        },
        {
          "name": "Обновление только фамилии",
          "request": {
            "method": "PATCH",
            "header": [
              {
                "key": "Content-Type",
                "value": "text/plain"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "\"НоваяФамилия\""
            },
            "url": {
              "raw": "http://localhost:8080/api/v1/students/1/lastname",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "v1", "students", "1", "lastname"]
            }
          }
        }
      ]
    },
    {
      "name": "DELETE Запросы",
      "item": [
        {
          "name": "Удалить студента по ID",
          "request": {
            "method": "DELETE",
            "header": [],
            "url": {
              "raw": "http://localhost:8080/api/v1/students/50",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "v1", "students", "50"]
            }
          }
        },
        {
          "name": "Удалить студента по email",
          "request": {
            "method": "DELETE",
            "header": [],
            "url": {
              "raw": "http://localhost:8080/api/v1/students/email/test.student@example.com",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "v1", "students", "email", "test.student@example.com"]
            }
          }
        },
        {
          "name": "Удалить всех студентов (осторожно!)",
          "request": {
            "method": "DELETE",
            "header": [],
            "url": {
              "raw": "http://localhost:8080/api/v1/students",
              "protocol": "http",
              "host": ["localhost"],
              "port": "8080",
              "path": ["api", "v1", "students"]
            }
          }
        }
      ]
    }
  ]
}
```

## 3. **cURL команды** (терминал)

### POST - Создание студента

```bash
curl -X POST http://localhost:8080/api/v1/students \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Тестовый",
    "lastName": "Студент",
    "email": "test.curl@example.com",
    "dateOfBirth": "2000-01-01",
    "age": 24
  }'
```

### PUT - Обновление студента

```bash
curl -X PUT http://localhost:8080/api/v1/students/1 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Обновленное",
    "lastName": "Имя",
    "email": "updated@example.com",
    "dateOfBirth": "1999-01-01",
    "age": 25
  }'
```

### PATCH - Частичное обновление

```bash
# Обновление имени
curl -X PATCH http://localhost:8080/api/v1/students/1/firstname \
  -H "Content-Type: text/plain" \
  -d "НовоеИмя"

# Обновление фамилии
curl -X PATCH http://localhost:8080/api/v1/students/1/lastname \
  -H "Content-Type: text/plain" \
  -d "НоваяФамилия"
```

### DELETE - Удаление

```bash
# Удалить по ID
curl -X DELETE http://localhost:8080/api/v1/students/1

# Удалить по email
curl -X DELETE http://localhost:8080/api/v1/students/email/test@example.com

# Удалить всех
curl -X DELETE http://localhost:8080/api/v1/students
```

## 4. **Браузерные инструменты**

### Chrome/Firefox Developer Tools

1. Откройте **F12 → Console**
2. Используйте `fetch()` API:

```javascript
// POST запрос
fetch('http://localhost:8080/api/v1/students', {
  method: 'POST',
  headers: {'Content-Type': 'application/json'},
  body: JSON.stringify({
    firstName: "Browser",
    lastName: "Test",
    email: "browser.test@example.com",
    dateOfBirth: "2000-01-01",
    age: 24
  })
})
.then(response => response.json())
.then(data => console.log(data));

// DELETE запрос
fetch('http://localhost:8080/api/v1/students/1', {
  method: 'DELETE'
})
.then(response => console.log('Deleted:', response.status));
```

## 5. **Порядок тестирования:**

### Рекомендуемая последовательность

1. **GET** `/api/v1/students` - проверить начальные данные
2. **POST** - создать тестового студента
3. **GET** по ID/email - проверить создание
4. **PUT/PATCH** - обновить данные
5. **GET** - проверить обновления
6. **DELETE** - удалить тестовые данные
7. **GET** - убедиться в удалении

## 🎯 **Быстрый старт:**

**Создайте файл `test-requests.http` и нажимайте "Send Request" над каждым запросом!**

Это самый удобный способ тестирования всех методов API! 🚀
