# Dubbo Service Interface Management Dashboard

A web-based management dashboard for Dubbo service interfaces, providing service discovery, interface documentation, and testing capabilities.

## Features

- **Application Classification**: Display all registered Dubbo applications
- **Interface List**: Show all service interfaces for each application
- **Interface Details**: View interface parameters, return values, and version information
- **Service Testing**: Simple interface for invoking services with custom parameters
- **Metrics Display**: Show service invocation success rate and response time statistics

## Technology Stack

- **Backend**: Spring Boot + Dubbo API
- **Frontend**: Thymeleaf + HTML5 + JavaScript
- **Registry**: Zookeeper

## Quick Start

### Prerequisites

- JDK 1.8 or higher
- Maven 3.6 or higher
- Zookeeper 3.6 or higher

### Build

```bash
cd dubbo-metrics-dashboard
mvn clean package -DskipTests
```

### Run

```bash
java -jar target/dubbo-metrics-dashboard-3.3.0-SNAPSHOT.jar
```

### Access

Open your browser and navigate to:
```
http://localhost:8080/dubbo-dashboard
```

## Configuration

### Application Properties

Edit `src/main/resources/application.properties` to configure:

```properties
# Server port
server.port=8080

# Zookeeper address
zookeeper.address=localhost:2181

# Dubbo registry address
dubbo.registry.address=zookeeper://localhost:2181
```

## Usage

1. **View Applications**: The homepage shows all registered Dubbo applications
2. **View Services**: Click on an application to see all its service interfaces
3. **View Interface Details**: Click on a service to see its methods, parameters, and return values
4. **Test Service**: Enter JSON parameters and click "Invoke" to test a service method
5. **View Metrics**: See service invocation statistics on the service details page

## API Endpoints

- `GET /dubbo-dashboard/` - Home page
- `GET /dubbo-dashboard/application/{appName}` - Application services
- `GET /dubbo-dashboard/service/{serviceKey}` - Service details
- `GET /dubbo-dashboard/api/stats/{serviceKey}` - Service statistics
- `POST /dubbo-dashboard/api/test/{serviceKey}` - Test service invocation

## Development

### Project Structure

```
dubbo-metrics-dashboard/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/apache/dubbo/metrics/dashboard/
│   │   │       ├── controller/       # Spring MVC controllers
│   │   │       ├── metadata/         # Metadata service client
│   │   │       ├── model/            # Data models
│   │   │       ├── registry/         # Registry client
│   │   │       └── DubboMetricsDashboardApplication.java
│   │   └── resources/
│   │       ├── templates/            # Thymeleaf templates
│   │       └── application.properties
│   └── test/
└── pom.xml
```

### Build with Maven

```bash
mvn clean compile
```

### Run in Development Mode

```bash
mvn spring-boot:run
```

## License

Apache License 2.0
