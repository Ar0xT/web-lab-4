# Lab 4 · Point in Area

ITMO Web Programming, Lab 4, variant 6769.
Tserendorj Ariunbat, group P3213.

![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Spring](https://img.shields.io/badge/Spring_MVC-6.2-6DB33F?logo=spring&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.1-005F0F?logo=thymeleaf&logoColor=white)
![WildFly](https://img.shields.io/badge/WildFly-42-1F5C99?logo=redhat&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-war-C71A36?logo=apachemaven&logoColor=white)
![JavaScript](https://img.shields.io/badge/JavaScript-ES_modules-F7DF1E?logo=javascript&logoColor=black)
![HTML5](https://img.shields.io/badge/HTML5-E34F26?logo=html5&logoColor=white)
![CSS3](https://img.shields.io/badge/CSS3-1572B6?logo=css3&logoColor=white)

A web app that checks whether a point lies inside an area on the plane. Points come from a form or a click on the graph, and the results are shared by all users.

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