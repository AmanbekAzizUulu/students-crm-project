# Launch Configuration Guide for Students CRM Project

## 📋 Overview

This guide explains how to use the `launch.json` file to run the Students CRM application with different Spring profiles.

## 🚀 Available Launch Configurations

### 1. **Launch App with PostgreSQL Profile**

- **Profile**: `postgresql`
- **Database**: PostgreSQL
- **Use Case**: Production-like environment with persistent database
- **Command**: Select this configuration in VS Code Debug panel

### 2. **Launch App with Dev Profile**

- **Profile**: `dev`
- **Database**: H2 in-memory
- **Use Case**: Development and testing
- **Features**:
  - H2 Console enabled at `/h2-console`
  - Auto-creates database schema
  - Detailed SQL logging

### 3. **Launch App with Default Profile**

- **Profile**: No active profile (uses default settings)
- **Database**: H2 in-memory
- **Use Case**: Quick testing without specific profile configuration

## 🛠 How to Use

### In VS Code

1. Open the **Run and Debug** panel (Ctrl+Shift+D)
2. Select desired configuration from dropdown
3. Click **Start Debugging** (F5) or **Run** (Ctrl+F5)

### Manual Command Line

```bash
# PostgreSQL Profile
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=postgresql"

# Dev Profile
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"

# Default Profile
mvn spring-boot:run
```

## 📊 Profile Comparison

| Profile | Database | Port | H2 Console | Log Level | Use Case |
|---------|----------|------|------------|-----------|----------|
| `postgresql` | PostgreSQL | 8080 | ❌ Disabled | INFO | Production |
| `dev` | H2 Memory | 8080 | ✅ Enabled | DEBUG | Development |
| `default` | H2 Memory | 8080 | ✅ Enabled | DEBUG | Testing |

## 🔧 Configuration Files

The application uses these configuration files:

- `application.yaml` - Base configuration
- `application-dev.yaml` - Development profile settings
- `application-postgresql.yaml` - PostgreSQL profile settings

## 🎯 Quick Start

### For Development

1. Select **"Launch App with Dev Profile"**
2. Application starts with H2 database
3. Access H2 Console at: `http://localhost:8080/h2-console`
4. Use JDBC URL: `jdbc:h2:mem:testdb`

### For PostgreSQL

1. Ensure PostgreSQL is running on `localhost:5432`
2. Database `students_db` must exist
3. Select **"Launch App with PostgreSQL Profile"**
4. Application connects to PostgreSQL

## 🐛 Troubleshooting

### Common Issues

**PostgreSQL Connection Failed:**

- Check if PostgreSQL service is running
- Verify database `students_db` exists
- Confirm credentials in `application-postgresql.yaml`

**Profile Not Loading:**

- Check `SPRING_PROFILES_ACTIVE` environment variable
- Verify profile name spelling in launch.json

**H2 Console Not Accessible:**

- Ensure using `dev` or `default` profile
- Check console path: `/h2-console`

## 📝 Notes

- All configurations use port **8080**
- Application accessible at: `http://localhost:8080`
- Health check at: `http://localhost:8080/health`
- Students API at: `http://localhost:8080/api/v1/students`

Choose the appropriate profile based on your development needs! 🎓
