# EA3 — Árboles Binarios (ABB) en Java

**Objetivo:** Implementar un Árbol Binario de Búsqueda (ABB) que permita **insertar**, **recorrer en inorden** y **buscar** números desde un **menú en consola**, para comprender la estructura y funcionamiento de los árboles binarios.

## ¿Qué es un Árbol Binario?

Un **árbol binario** Es una estructura de datos en la que cada nodo puede tener máximo dos hijos; uno izquierdo y uno derecho.

## Partes básicas:
-Raiz(root): el nodo de arriba, el primero \
-Hijo izquierdo y derecho: son los nodos conectados haca abajo desde un nodo\
-Altura: cuántos niveles tiene el árbol desde la raíz hasta la hoja más lejana.\
-Subárbol: cualquier nodo con todos sus descendientes.\
-Hoja (leaf): nodo sin hijos.\

Para recorrer un árbol binario puedes hacerlo de cuatro maneras: en preorden ves primero el nodo, luego el hijo izquierdo y después el derecho; en inorden visitas izquierdo, luego el nodo y al final derecho (en un BST queda ordenado) el cual sería un árbol binario de búsqueda (BST); en postorden recorres izquierdo y derecho terminando con el nodo;  por niveles lees de arriba hacia abajo, nivel por nivel, usando una cola. Cada orden sirve según cuándo necesites procesar cada nodo.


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
```
## Captura de pantalla del código
![ejecucion-en-code.png](ejecucion-en-code.png)
<img width="1383" height="620" alt="Captura de pantalla 2025-09-21 a la(s) 7 30 04 p m" src="" />
