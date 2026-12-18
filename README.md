# Teacher and address API

A one-to-one JPA relationship between teachers and addresses.

Use `/api/v1/teachers/getAll` and `/api/v1/addresses/get`. The original customer and profile paths remain as aliases.

## Local development

Use Java 17+ and Maven. Create a disposable MySQL database and set `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME` and `SPRING_DATASOURCE_PASSWORD` before testing. Hibernate updates the schema. Run `mvn test` and `mvn spring-boot:run` from the module directory.

- [Application](./src/main/java)

[Java coursework index](https://github.com/Aziz-Alharbi/Tuwaiq)
