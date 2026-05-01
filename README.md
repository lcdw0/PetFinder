# 🐶 PetFinder - Aplicación de perros perdidos

## 📌 Descripción

PetFinder es una aplicación móvil desarrollada en Android Studio utilizando Kotlin y Jetpack Compose. Su objetivo es facilitar la publicación y consulta de reportes de perros perdidos o encontrados, permitiendo a los usuarios compartir información relevante como nombre, características, ubicación y contacto.

La aplicación está enfocada en mejorar la organización de la información y ofrecer una interfaz clara para ayudar a reunir mascotas con sus dueños.

---

## 🎯 Objetivo del proyecto

Implementar un sistema de navegación entre múltiples pantallas utilizando Jetpack Compose, aplicando conceptos como:

- Navegación entre pantallas
- Flujo de usuario
- Manejo de formularios
- Componentes interactivos

---

## 📱 Pantallas implementadas

La aplicación cuenta con las siguientes pantallas:

### 🔐 1. Login / Registro
- Ingreso de usuario
- Validación básica de correo y contraseña

### 🏠 2. Inicio (Feed)
- Lista de reportes de perros
- Navegación a detalle
- Acceso a perfil
- Crear nuevo reporte

### ➕ 3. Crear reporte
- Subida de foto (obligatoria)
- Nombre del perro (solo letras)
- Tipo de reporte (Perdido / Encontrado)
- Datos del perro
- Validación de teléfono y correo

### 📄 4. Detalle del reporte
- Información completa del perro
- Imagen del perro
- Datos de contacto

### 👤 5. Perfil
- Edición de datos del usuario
- Validación de correo electrónico
- Validación de número telefónico con código de país

---

## 🔄 Flujo de navegación

Login → Inicio → Crear reporte → Inicio → Detalle → Perfil

---

## 🛠️ Tecnologías utilizadas

- Kotlin
- Jetpack Compose
- Navigation Compose
- Material 3
- Coil (para manejo de imágenes)
- libphonenumber (validación de teléfonos)

---

## ⚙️ Instrucciones de ejecución

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/TU-USUARIO/petfinder.git
