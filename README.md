# Banco · Plataforma de Validación Biométrica y Core Bancario

**Rol:** Tech Lead / Desarrollador Full Stack · **Periodo:** Dic 2020 – Actualidad · **Ubicación:** Querétaro, México

> Sistema de alta criticidad del sector bancario mexicano para la validación biométrica de clientes, procesamiento OCR y operaciones del núcleo bancario. Repositorio documental: el código fuente pertenece a la plataforma propietaria (NDA).

## Contexto de negocio

Plataforma que da soporte a la validación de identidad de clientes mediante biometría y lectura de documentos con OCR, así como a procesos del core bancario. Se opera en un ambiente regulado con requisitos exigentes de disponibilidad, trazabilidad y cumplimiento normativo.

## Reto técnico

- Alta disponibilidad y baja latencia en las validaciones biométricas en línea.
- Integración con proveedores de biometría y motores de OCR.
- Orquestación de servicios entre el frontend y los sistemas centrales del banco.
- Despliegue de nuevos componentes sin interrumpir la operación.

## Rol y responsabilidades

- Liderazgo técnico de un equipo bajo Scrum: lineamientos de código y auditoría de microservicios.
- Diseño, desarrollo y despliegue de microservicios con Spring Boot.
- Diseño y consumo de APIs RESTful optimizadas para validación biométrica y sistemas OCR.
- Modelado, optimización y administración de bases de datos relacionales (Oracle y PostgreSQL).
- Configuración de pipelines de CI/CD con Jenkins y despliegues automatizados en OpenShift.
- Desarrollo de frontend con Angular (5 y 14) y configuración de servidores Tomcat.

## Arquitectura y decisiones

- **Backend:** microservicios con Spring Boot, Spring MVC y Spring Security; sincronización asíncrona con Kafka; persistencia con JPA/Hibernate y MyBatis sobre Oracle y PostgreSQL; caché con Redis.
- **Frontend:** aplicaciones Angular (5 y 14) que consumen las APIs RESTful.
- **Plataforma:** contenedores con Docker, orquestación y despliegue en OpenShift, pipelines de CI/CD con Jenkins.
- **Proceso:** Scrum como marco de trabajo; patrones de diseño, SOLID y Clean Code como estándares del equipo.

## Stack tecnológico

`Java (SE/EE)` · `Spring Boot` · `Spring MVC` · `Spring Security` · `JPA/Hibernate` · `MyBatis` · `Kafka` · `Microservicios` · `APIs RESTful` · `Oracle` · `PostgreSQL` · `Redis` · `Angular (5, 8, 14)` · `Docker` · `OpenShift` · `Jenkins` · `Tomcat` · `Git` · `Scrum` · `Patrones de Diseño` · `SOLID` · `Clean Code` · `Arquitectura de Software`

## Logros y aportaciones

- Diseño, desarrollo y despliegue de microservicios robustos y escalables con Spring Boot.
- Definición y consumo de APIs RESTful optimizadas para validación biométrica y sistemas OCR.
- Modelado, optimización y administración de bases de datos relacionales en Oracle y PostgreSQL.
- Configuración de pipelines de CI/CD con Jenkins y despliegues automatizados en OpenShift.
- Desarrollo de frontend con Angular 5 y Angular 14, y configuración de servidores Tomcat.
- Establecimiento de lineamientos de desarrollo y versionamiento de servicios.
- Auditoría de microservicios del equipo y aplicación del modelo Scrum como Tech Lead.

## Estructura del repositorio

```
├── README.md          # Este documento
├── LICENSE            # Licencia MIT
├── SECURITY.md        # Política de seguridad
├── CONTRIBUTING.md    # Guía de contribución
└── .gitignore
```

## Cómo ejecutar

Este repositorio documenta la experiencia de un sistema propietario. La configuración de despliegue (OpenShift, pipelines de Jenkins) responde a estándares internos del proyecto y no se distribuye por confidencialidad.