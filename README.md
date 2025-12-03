# Conversor de Monedas – Consola en Java

Este proyecto es un sistema desarrollado en **Java 21**, diseñado para convertir entre diferentes monedas utilizando un servicio externo de tipo de cambio.  
El sistema mantiene un historial de conversiones realizadas durante la ejecución y proporciona una interfaz de consola simple e intuitiva.

El proyecto utiliza la librería **Gson 2.10.1** como librería externa ya incluida y configurada para parseo de JSON, y se integra con **ExchangeRate-API** para obtener los tipos de cambio actualizados.

---

## Características Principales

- Conversión entre varias monedas (USD, EUR, ARS, MXN, etc.).
- Historial de conversiones con fecha y hora.
- Menú interactivo en consola con opciones claras:
    1. Convertir moneda
    2. Ver historial de conversiones
    3. Salir del programa

---

## Requisitos

- Java 21
- Conexión a internet para acceder a la API
- Archivo `resources/config.properties` con tu API Key:
  api_key=TU_API_KEY_AQUI
- Librería **Gson 2.10.1** incluida como librería externa en el proyecto (`lib/gson-2.10.1.jar`) y ya configurada en el classpath del IDE.

---

## Instalación y Ejecución

1. Descargar el repositorio.
2. Configurar el archivo `resources/config.properties` con tu API Key.
3. Abrir el proyecto en tu IDE.
4. Ejecutar la clase **Main.java**.

---

## Uso del Programa y Capturas

### Menú Principal
El programa inicia mostrando las opciones disponibles al usuario: convertir moneda, ver historial o salir.

![Menú](anexos/imagenes/menu.png)

---

### Convertir Moneda
El usuario ingresa el código de la moneda de origen, el código de la moneda de destino y la cantidad a convertir.  
El sistema realiza la conversión utilizando la API y muestra el resultado en consola, además de guardarlo en el historial.

![Convertir Moneda](anexos/imagenes/conversion.png)

---

### Ver Historial de Conversiones
Muestra todas las conversiones realizadas con la fecha, monto y resultado. Permite al usuario revisar todas las operaciones hechas durante la sesión.

![Historial de Conversiones](anexos/imagenes/historial.png)

---

### Salir
Finaliza la ejecución del programa.

![Salir](anexos/imagenes/salir.png)

---

## Diagramas del Proyecto

Se incluyen en `anexos/diagramas/diagramas.pdf`. Contiene:

- Diagrama de clases
- Diagrama de flujo de la aplicación
- Diagrama de casos de uso

---

## Referencias
- [ExchangeRate-API](https://www.exchangerate-api.com)
- [Documentación ExchangeRate-API](https://www.exchangerate-api.com/docs)
