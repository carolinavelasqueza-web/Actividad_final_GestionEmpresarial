# Sistema de Gestión Empresarial

## 👤 Autor
**Carolina Velasquez**

## 📚 Descripción
Sistema de gestión empresarial desarrollado en Java que implementa:
- Manejo de excepciones personalizadas
- Concurrencia con hilos (Thread/Runnable)
- Persistencia de datos con JDBC (MySQL)
- Patrones de diseño: Singleton, Factory, Strategy, Memento

## ✨ Características

### 1. 🔒 Manejo de Errores
- Excepciones personalizadas: `EmpleadoNoEncontradoException`, `DatosInvalidosException`
- Validación de entradas de usuario
- Mensajes amigables sin colapsar el sistema

### 2. 🧵 Concurrencia
- Cálculo de nómina en segundo plano
- Uso de hilos (Thread) para procesamiento paralelo
- Interfaz responsiva durante operaciones pesadas

### 3. 💾 Persistencia (JDBC)
- Conexión a MySQL mediante JDBC
- Historial de auditoría persistente
- Operaciones CRUD en base de datos

## 📋 Requisitos

- Java JDK 17 o superior
- XAMPP (Apache + MySQL)
- MySQL Connector/J 9.6.0 (descargar aparte)

## 🛠️ Instalación

### 1. Clonar el repositorio
```bash
git clone https://github.com/TU_USUARIO/Actividad3_GestionEmpresarial.git
cd Actividad3_GestionEmpresarial