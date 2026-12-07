# Lab 4 · Point in Area

ITMO Web Programming, Lab 4, variant 6769.
Tserendorj Ariunbat, group P3213.

![Java](docs/badges/java.svg) ![Spring MVC](docs/badges/spring.svg) ![Thymeleaf](docs/badges/thymeleaf.svg) ![WildFly](docs/badges/wildfly.svg) ![Maven](docs/badges/maven.svg) ![JavaScript](docs/badges/javascript.svg) ![HTML](docs/badges/html.svg) ![CSS](docs/badges/css.svg)

A web app that checks whether a point lies inside an area on the plane. Points come from a form or a click on the graph, and the results are shared by all users.

## Screenshots

![Main page](docs/screenshots/main.png)

| Statistics | Validation |
| --- | --- |
| ![Statistics](docs/screenshots/stats-dialog.png) | ![Validation](docs/screenshots/validation.png) |

## Features

- Point check page with a canvas graph, a form and a results table
- Statistics page with totals and a confirmation window to clear all results
- Validation in the browser and again on the server
- Server-rendered pages with Thymeleaf, no Spring Boot

## Report

- [Report (Word)](docs/report.docx)
- [Report (PDF)](docs/report.pdf)

## Build and run

```
mvn clean package
```

Copy `target/lab4.war` into `standalone/deployments` of your WildFly, with the ports in `standalone.xml` set to your own portbase. Then open `http://localhost:<your-port>/lab4/`.