# Europass CV JSON Persistence Application

## Overview

This is a Spring Boot application designed to handle Europass CV data persistence with JSON conversion capabilities. The application manages the conversion and persistence of Europass CV data from JSON format to a relational database structure.

## Architecture

### Class and Sequence Diagram

The following diagrams illustrates the overall architecture, including class relationships and the JSON conversion and persistence flow:

#### Class Diagram

![Json Conversion and Persistence Class Diagram](CV_Structure_class.png)

#### Sequence Diagram

![Json Conversion and Persistence Architecture](Json_Coversion_and_Persistence.png)

## Project Structure

```
europass/
├── src/
│   ├── main/
│   │   ├── java/ntt/cv/europass/
│   │   │   ├── EuropassApplication.java          # Main application entry point
│   │   │   ├── dto/                              # Data Transfer Objects
│   │   │   │   ├── ResumeDTO.java
│   │   │   │   ├── ExperienceDTO.java
│   │   │   │   ├── EducationDTO.java
│   │   │   │   ├── SkillDTO.java
│   │   │   │   └── ... (other DTOs)
│   │   │   ├── entity/                           # JPA Entity Classes
│   │   │   │   ├── Resume.java
│   │   │   │   ├── Experience.java
│   │   │   │   ├── Education.java
│   │   │   │   └── ... (other entities)
│   │   │   ├── mapper/                           # Entity-DTO Mappers
│   │   │   ├── repository/                       # Spring Data JPA Repositories
│   │   │   ├── service/                          # Business Logic Services
│   │   │   └── runner/                           # Application Runners
│   │   └── resources/
│   │       ├── application.properties            # Configuration
│   │       └── europass_cv.json                  # Sample CV data
│   └── test/
│       └── java/ntt/cv/europass/
│           └── EuropassApplicationTests.java     # Test cases
└── pom.xml                                        # Maven configuration

```

## Key Components

### DTOs (Data Transfer Objects)

- `ResumeDTO` - Resume information container
- `ExperienceDTO` - Work experience details
- `EducationDTO` - Educational qualifications
- `SkillDTO` - Professional skills
- `LanguageDTO` & `LanguageProficiencyDTO` - Language proficiency information
- `CertificateDTO` - Certifications and achievements
- And other related DTOs

### Entities

- JPA Entity classes corresponding to each DTO for database persistence
- Established relationships between entities to maintain data integrity

### Mappers

- `AddressMapper`, `CertificateMapper`, `EducationMapper`, etc.
- Convert between DTOs and Entity objects

### Repositories

- Spring Data JPA repositories for CRUD operations and custom queries

### Services

- Business logic layer handling data processing and transformations

## Getting Started

### Prerequisites

- Java 11 or higher
- Maven 3.6.0 or higher
- Relational Database (configured in `application.properties`)

### Building the Project

```bash
cd europass
./mvnw clean install
```

### Running the Application

```bash
./mvnw spring-boot:run
```

## JSON Conversion and Persistence Workflow

1. **Load JSON Data**: The application reads Europass CV data from JSON files (e.g., `europass_cv.json`)
2. **Deserialize**: JSON data is deserialized into DTO objects
3. **Map**: DTOs are mapped to JPA Entity objects
4. **Persist**: Entities are persisted to the relational database via repositories
5. **Retrieve**: Data can be retrieved and serialized back to JSON format as needed

## Testing

Run the test suite:

```bash
./mvnw test
```

Test results are available in `target/surefire-reports/`

## Configuration

Application properties can be configured in `src/main/resources/application.properties`:

- Database connection settings
- Logging configuration
- Spring Boot settings

## Technologies Used

- **Framework**: Spring Boot
- **ORM**: Spring Data JPA / Hibernate
- **Build Tool**: Maven
- **Data Format**: JSON
- **Database**: Relational Database (configurable)

## Related Documentation

- [SPECIFICATION-EDITED.pdf](SPECIFICATION-EDITED.pdf) - Project specification
- [Json_Coversion_and_Persistence.pdf](Json_Coversion_and_Persistence.pdf) - Detailed architecture documentation

## License

This project is part of an internship program at NTT.

---

**Last Updated**: April 2026
