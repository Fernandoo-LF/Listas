# Implementación de ArrayList en Java

## Descripción

Este proyecto consiste en la implementación de una estructura de datos **ArrayList** utilizando arreglos en Java, sin hacer uso de la clase `java.util.ArrayList`.

Como parte de la práctica se implementó la interfaz `Lista<E>`, desarrollando todos los métodos solicitados para agregar, eliminar, consultar y administrar elementos dentro de la colección.

Además, se realizó una clase `App` para probar el funcionamiento de cada uno de los métodos implementados.

---

## Objetivo

Implementar una lista dinámica utilizando arreglos, aplicando los conceptos de:

- Interfaces
- Clases genéricas
- Arreglos
- Iteradores (`Iterator`)
- Manejo de excepciones
- Programación Orientada a Objetos
- Control de versiones con Git y GitHub

---

# Estructura del proyecto

```
Listas
│
├── src
│   ├── Lista.java
│   ├── ArrayList.java
│   └── App.java
│
├── DiagramaClase.png
└── README.md
```

---

# Clases del proyecto

## Lista.java

Es una interfaz genérica que define las operaciones básicas que cualquier implementación de una lista debe realizar.

Entre ellas:

- Agregar elementos
- Eliminar elementos
- Consultar elementos
- Convertir la lista en un arreglo
- Limpiar la lista
- Conocer el número de elementos

---

## ArrayList.java

Implementa la interfaz `Lista<E>`.

Internamente utiliza un arreglo de objetos (`Object[]`) para almacenar los elementos.

Cuando el arreglo se llena, aumenta automáticamente su tamaño para permitir seguir agregando elementos.

También implementa la interfaz `Iterable`, lo que permite recorrer la colección mediante un ciclo `for-each`.

---

## App.java

Clase principal del proyecto.

Aquí se realizaron las pruebas necesarias para comprobar el funcionamiento de todos los métodos implementados.

---

# Ejecución del proyecto

Para compilar y ejecutar el proyecto se utilizó **Git Bash**.

## 1. Entrar a la carpeta del proyecto

```bash
cd Downloads/Listas
```

## 2. Compilar los archivos Java

```bash
javac src/*.java
```

Este comando compila todos los archivos `.java` que se encuentran dentro de la carpeta `src`.

## 3. Ejecutar la clase principal

```bash
java -cp src App
```

Este comando ejecuta la clase `App`, que contiene el método `main`.

## 4. Salida esperada

```text
AGREGAR ELEMENTOS
Inicio
Medio
A
B
Numero de elementos: 4

CONSULTAR:
Elemento en posicion 0: Inicio
Elemento en posicion 2: A

ELIMINAR:
Eliminado inicio: Inicio
Eliminado final: B
Eliminado posicion 0: Medio
Eliminado normal: A
Lista vacia: true

LIMPIAR LISTA
Lista vacia despues de limpiar: true
Numero de elementos: 0
```
# Diagrama de clases UML

El siguiente diagrama representa la estructura del proyecto, mostrando la relación entre la interfaz `Lista<E>`, la clase `ArrayList<E>` y la clase `App`.

<p align="center">
    <img src="DiagramaClaseUML.png" width="900">
</p>