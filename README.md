# 🚗 TP Final POO – Sistema de Gestión de Garaje

## 📌 Descripción
Proyecto correspondiente al **Trabajo Práctico Final de la materia Programación Orientada a Objetos**, desarrollado en **Java**.

El sistema simula la gestión de un **garaje**, permitiendo registrar distintos tipos de vehículos, controlar la capacidad máxima y calcular información general como el precio total del cambio de ruedas y el kilometraje promedio.

---

## 🛠️ Tecnologías utilizadas
- **Lenguaje:** Java  
- **JDK:** 25  
- **IDE:** Eclipse  
- **Paradigma:** Programación Orientada a Objetos (POO)  
- **Control de versiones:** Git / GitHub  

---

## ⚙️ Funcionalidades
- Ingreso de vehículos al garaje.
- Control de capacidad máxima con aviso cuando no hay lugar.
- Retiro de vehículos.
- Cálculo del precio total del cambio de ruedas.
- Cálculo del kilometraje promedio.
- Visualización de información general del garaje.
- Visualización de información individual de cada vehículo.

---

## 🚘 Tipos de vehículos soportados
El sistema maneja distintos tipos de vehículos, todos derivados de una clase abstracta `Vehiculo`:

- Auto  
- Moto  
- Camioneta  
- Camión  
- Casa Rodante  

Cada vehículo comparte atributos comunes:
- Marca  
- Kilometraje  
- Cantidad de ruedas  

Y posee atributos específicos según su tipo.

---

## 🧠 Conceptos de POO aplicados

### 🔹 Abstracción
Se utiliza una **clase abstracta `Vehiculo`** para definir atributos y métodos comunes.

### 🔹 Encapsulamiento
Los atributos son privados y se accede a ellos mediante **getters y setters**.

### 🔹 Herencia
Las clases `Auto`, `Moto`, `Camioneta`, `Camion` y `CasaRodante` heredan de `Vehiculo`.

### 🔹 Polimorfismo
El garaje trabaja con una colección de objetos `Vehiculo`, permitiendo tratar de forma uniforme a todos los tipos de vehículos.

### 🔹 Composición
La clase `Garaje` contiene una colección de vehículos.

---

## 📂 Estructura del proyecto

src/
├── sistemaGaraje/
│ ├── Garaje.java
│ └── GarajeTest.java
│
└── vehiculos/
├── Vehiculo.java
├── Auto.java
├── Moto.java
├── Camioneta.java
├── Camion.java
└── CasaRodante.java


---

## ▶️ Ejecución
El programa se ejecuta desde la clase:


En el método `main` se:
- crea el garaje,
- se instancian distintos vehículos,
- se ingresan al sistema,
- y se muestra por consola toda la información requerida.

---

## 📊 UML
El proyecto incluye un **diagrama UML de clases** donde se representan:
- relaciones de herencia,
- composición,
- atributos y métodos principales.

---

## 👤 Autor
**Santiago Sanabria**  
Trabajo Práctico Final – Programación Orientada a Objetos



