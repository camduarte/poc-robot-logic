# poc-robot-logic - chuduapps

Pruebas de automatización periférica utilizando Java **Robot API**. 
Este proyecto es la base técnica para un futuro teclado virtual.

## ⚠️ Requisito Crítico (Linux/Ubuntu)
Para que la simulación de teclado y mouse funcione correctamente, **NO se debe usar Wayland**. 
Es necesario iniciar sesión en **X11 (Xorg)**. 

Para verificar tu sesión, ejecuta:
`echo $XDG_SESSION_TYPE`

## 🛠️  Requisitos de Desarrollo
* **JDK:** 25
* **Maven:** 3.9.x
* **SO:** Ubuntu 24.04 (o compatible con Xorg)

## 🚀 Instalación y Ejecución
1. Compilar el proyecto:
   ```bash
   mvn install
   ```
2. Ejecutar la prueba:
   ```bash
   mvn exec:java
   ```
## ⚖️  Licencia
Este proyecto es software libre bajo la licencia GNU GPL v3. Consulta el archivo LICENSE para más detalles.
Copyright (c) 2026 chuduapps.
