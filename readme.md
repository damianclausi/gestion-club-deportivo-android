# 📱 Club Deportivo Android

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/kotlin-%237F52FF.svg?style=for-the-badge&logo=kotlin&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-02303A.svg?style=for-the-badge&logo=Gradle&logoColor=white)
![Build Status](https://img.shields.io/badge/build-passing-brightgreen?style=for-the-badge)

Una aplicación móvil nativa para la gestión integral de un club deportivo. Este proyecto representa la modernización y profesionalización de un desarrollo académico, integrando mejores prácticas de ingeniería de software y DevOps.

---

## Origen y Créditos Académicos

Este proyecto nació como parte de la **Tecnicatura Superior en Desarrollo de Software** en el **[IFTS N° 29](https://ifts29.com.ar/)**.

Fue desarrollado originalmente por el equipo **"El Quinto Elemento"**:
*   **Antonio Gill**
*   **Cristian Descosido**
*   **Damián Andrés Clausi**

Repositorio original: [clubdeportivomobile](https://github.com/TDS-IFTS29/clubdeportivomobile) *(Link referencial)*

Esta versión es un fork personal con el objetivo de **refactorizar el código base, mejorar la arquitectura e implementar pipelines de CI/CD** como parte de un proceso de aprendizaje continuo.

---

## Funcionalidades Principales

La aplicación gestiona la lógica de negocio de un club deportivo, permitiendo la administración de usuarios y cobros.

### Gestión de Accesos y Roles
El sistema cuenta con autenticación segura y diferentes niveles de acceso:

*   **Administrador** (`User: admin` / `Pass: admin`): Acceso total al sistema, auditoría y reportes financieros.
*   **Empleado** (`User: prueba` / `Pass: 123456`): Gestión diaria de socios. *Nota: No tiene permisos para listar socios morosos.*

### Módulos del Sistema
*   **Registro de Socios**: Altas, bajas y modificaciones de perfiles de socios.
*   **Gestión de Cuotas**: Control de estados de pago (al día / moroso).
*   **Actividades**: Administración de las disciplinas deportivas disponibles.

---

## Galería de Imágenes

| Login | Dashboard Admin |
|:---:|:---:|
| <img src="docs/screenshots/login.png" alt="Login" width="300"/> | <img src="docs/screenshots/dashboard.png" alt="Dashboard" width="300"/> |

| Gestión de Socios | Pagos y Cuotas |
|:---:|:---:|
| <img src="docs/screenshots/socios.png" alt="Gestión de Socios" width="300"/> | <img src="docs/screenshots/pagos.png" alt="Pagos" width="300"/> |


---

## Guía de Instalación y Ejecución

Para ejecutar este proyecto localmente en un entorno de desarrollo:

### Prerrequisitos
*   Android Studio Iguana | 2023.2.1 o superior.
*   JDK 17.

### Pasos
1.  **Clonar el repositorio**:
    ```bash
    git clone https://github.com/damianclausi/club-deportivo-android.git
    ```
2.  **Abrir en Android Studio**:
    Selecciona `Open` y navega hasta la carpeta raíz del proyecto clonado.
3.  **Sincronizar Gradle**:
    Espera a que se descarguen las dependencias y se indexe el proyecto.
4.  **Configurar Run/Debug Configuration**:
    *   Ve a `Edit Configurations` -> `+` -> `Android App`.
    *   **Name**: `App`
    *   **Module**: `Club_Deportivo.app`
5.  **Ejecutar**:
    Conecta un dispositivo físico o inicia un emulador y presiona `Run` (Shift+F10).

---
