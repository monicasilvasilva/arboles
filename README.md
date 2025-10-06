# EA3 — Árboles Binarios (ABB) en Java

**Objetivo:** Implementar un Árbol Binario de Búsqueda (ABB) que permita **insertar**, **recorrer en inorden** y **buscar** números desde un **menú en consola**, para comprender la estructura y funcionamiento de los árboles binarios.

## ¿Qué es un Árbol Binario de Búsqueda?

Un **árbol binario** es una estructura de datos donde cada nodo tiene como máximo dos hijos: **izquierdo** y **derecho**.  
Un **Árbol Binario de Búsqueda (ABB)** mantiene un **orden**:

- Los valores del **subárbol izquierdo** son **menores** que la clave del nodo.
- Los valores del **subárbol derecho** son **mayores** que la clave del nodo.
- (En esta implementación) **Duplicados** se **ignoran**.

### Recorrido **inorden**
Visita izquierda → nodo → derecha.  
En un ABB, este recorrido **imprime los datos en orden ascendente**.

## ¿Cómo lo implementamos?

- **Clases principales:**
    - `Node`: representa cada nodo (clave entera, hijo izquierdo y derecho).
    - `BinarySearchTree`: inserta, busca y recorre en inorden.
    - `Main`: menú en consola para interactuar.

- **Operaciones:**
    - `insert(int key)`: inserta si no existe (duplicados ignorados).
    - `search(int key)`: devuelve `true/false`.
    - `inorder()`: muestra los elementos de menor a mayor.

- **Complejidad (promedio):**
    - Búsqueda/Inserción: `O(log n)` (puede degradar a `O(n)` si el árbol queda desbalanceado).

## Requisitos

- **Java 8+** (recomendado Java 17+).
- Consola/terminal o IDE (IntelliJ, VS Code, NetBeans, Eclipse).

## Cómo ejecutar

### Opción A — Consola
```bash
# 1) Compilar
javac Main.java

# 2) Ejecutar
java Main
