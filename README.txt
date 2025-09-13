# Serenity Screenplay Automation

Este proyecto es un framework de automatización de pruebas construido con Selenium, Serenity, Cucumber y el patrón Screenplay. Está diseñado para facilitar la prueba de aplicaciones web con enfoque en mantenibilidad y legibilidad.

## Estructura del Proyecto

El proyecto sigue una estructura estándar de Maven y está organizado de la siguiente manera:

```
PRUEBATECNICASOFKA
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── sofka
│   │   │           ├── model
│   │   │           ├── pages
│   │   │           │   └── ComprasPage.java
│   │   │           ├── tasks
│   │   │           │   └── ComprasTask.java
│   │   │           ├── stepdefinitions
│   │   │           │   └── ComprasStepDefinition.java
│   │   │           ├── questions
│   │   │           │   └── ValidationQuestion.java
│   │   │           └── utils
│   │   └── resources
│   │       └── serenity.conf
│   └── test
│       ├── java
│       │   └── com
│       │       └── sofka
│       │           └── runners
│       │               └── CucumberTestSuite.java
│       └── resources
│           └── features
│               └── Compras.feature
├── target
├── pom.xml
└── README.md
```

## Instrucciones de Configuración

 **Configurar WebDriver**: 
   El archivo `serenity.conf` en `src/main/resources` contiene la configuración para el WebDriver. Asegúrate de que el tipo de navegador esté configurado según tu preferencia.

5. **Ejecutar las Pruebas**: 
   - instala las dependencias necesarias
      mvn clean install

   - Puedes ejecutar las pruebas de Cucumber usando el siguiente comando de Maven:
      mvn clean verify

   - Para generar el reporte de la prueba
      mvn net.serenity-bdd.maven.plugins:serenity-maven-plugin:4.2.34:aggregate



