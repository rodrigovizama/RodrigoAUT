# RodrigoAUT — Suite de Automatización QA End-to-End con CI/CD y Docker

Proyecto de portafolio de ingeniería de aseguramiento de calidad (**QA Automation**) que implementa un flujo completo de pruebas automatizadas End-to-End (UI + Base de Datos) sobre una aplicación web Java, orquestado de forma completamente autónoma mediante Jenkins** y Docker Compose**.

---

## Arquitectura del Pipeline CI/CD

El flujo de integración y entrega continua está diseñado para ejecutarse sin dependencias de entornos locales (como servidores IDE activos), aprovisionando infraestructura efímera y limpia en cada ejecución:

```text
[GitHub (main)] 
       │
       ▼
[Jenkins Pipeline]
       ├── 1. Build & Package ──► Maven compila y empaqueta RodrigoAUT.war
       ├── 2. Provisioning    ──► Docker Compose levanta MySQL 8.0 + Tomcat 10.1
       ├── 3. E2E Testing     ──► Selenium WebDriver + TestNG + JDBC Validations
       └── 4. Post-Actions    ──► Archiva ExtentReports (HTML + Capturas) y destruye contenedores