# Database Setup Guide

## Option 1: Using H2 In-Memory Database (Quick Start)

The application is currently configured to use H2 in-memory database by default. This allows you to test the application without installing PostgreSQL.

**To run with H2:**
```bash
mvn spring-boot:run
```

**Access H2 Console:**
- URL: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:dacinc_db`
- Username: `sa`
- Password: (leave empty)

**Note:** H2 is an in-memory database. All data will be lost when the application stops.

---

## Option 2: Using PostgreSQL (Production)

### Installation (Ubuntu/Debian)

```bash
# Update package list
sudo apt update

# Install PostgreSQL
sudo apt install postgresql postgresql-contrib

# Start PostgreSQL service
sudo systemctl start postgresql
sudo systemctl enable postgresql

# Set password for postgres user
sudo -u postgres psql -c "ALTER USER postgres PASSWORD 'postgres';"
```

### Create Database

```bash
# Login to PostgreSQL
sudo -u postgres psql

# Create database
CREATE DATABASE dacinc_db;

# Exit
\q
```

### Update application.properties

Edit `src/main/resources/application.properties` and uncomment PostgreSQL configuration:

```properties
# PostgreSQL Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/dacinc_db
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.datasource.driver-class-name=org.postgresql.Driver
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

# Comment out H2 configuration
#spring.datasource.url=jdbc:h2:mem:dacinc_db;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
#spring.datasource.driver-class-name=org.h2.Driver
#spring.datasource.username=sa
#spring.datasource.password=
#spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.H2Dialect
```

### Installation (macOS)

```bash
# Using Homebrew
brew install postgresql@14
brew services start postgresql@14

# Create database
createdb dacinc_db
```

### Installation (Windows)

1. Download PostgreSQL from https://www.postgresql.org/download/windows/
2. Install with default settings
3. During installation, set password for `postgres` user
4. Use pgAdmin or psql to create database:
   ```sql
   CREATE DATABASE dacinc_db;
   ```

---

## Verify Database Connection

### For PostgreSQL:
```bash
psql -h localhost -U postgres -d dacinc_db
```

### For H2:
Access http://localhost:8080/h2-console after starting the application

---

## Troubleshooting

### PostgreSQL Connection Refused

1. **Check if PostgreSQL is running:**
   ```bash
   sudo systemctl status postgresql  # Linux
   brew services list                # macOS
   ```

2. **Start PostgreSQL:**
   ```bash
   sudo systemctl start postgresql   # Linux
   brew services start postgresql@14 # macOS
   ```

3. **Check PostgreSQL port:**
   ```bash
   sudo netstat -tlnp | grep 5432    # Linux
   lsof -i :5432                      # macOS
   ```

4. **Verify PostgreSQL is accepting connections:**
   Edit `/etc/postgresql/*/main/postgresql.conf` and ensure:
   ```conf
   listen_addresses = 'localhost'
   ```

   Edit `/etc/postgresql/*/main/pg_hba.conf` and ensure:
   ```conf
   host    all             all             127.0.0.1/32            md5
   ```

### Database Already Exists Error

If you see "database already exists" error:
```sql
DROP DATABASE dacinc_db;
CREATE DATABASE dacinc_db;
```

---

## Quick Switch Between H2 and PostgreSQL

You can use Spring profiles:

**Run with H2:**
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```

**Run with PostgreSQL:**
```bash
mvn spring-boot:run
# (with PostgreSQL config in application.properties)
```

