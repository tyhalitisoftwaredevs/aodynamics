<<<<<<< HEAD
# aodynamics
=======
# AODynamics Website

A Java 17 / Spring Boot website for AODynamics, with responsive Home, Services, Store Gallery, About, and Contact pages. Contact inquiries are validated and saved to a local H2 database by default.

## Run locally

Open this directory as a Maven project in IntelliJ IDEA, Eclipse, or VS Code, then run `com.aodynamics.site.AODynamicsApplication`.

Alternatively, with Maven installed:

```sh
mvn spring-boot:run
```

Visit [http://localhost:8080](http://localhost:8080).

## Configuration

The default H2 database is stored under `data/` and is ignored by Git. To use MySQL, provide its JDBC URL, username, and password:

```sh
DATABASE_URL='jdbc:mysql://localhost:3306/aodynamics' \
DATABASE_USERNAME='your-user' \
DATABASE_PASSWORD='your-password' \
mvn spring-boot:run
```

The supplied business email and phone number are shown on the site. Override them with `AODYNAMICS_CONTACT_EMAIL` and `AODYNAMICS_PHONE`, or configure `AODYNAMICS_ADDRESS` to publish a location. Do not commit credentials.

The contact form currently saves inquiries to the configured database; email delivery and an authenticated inquiry-management screen still need business configuration before production use.
>>>>>>> 53b404f (First commit - AODynamics website)
