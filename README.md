# RegisDev API

API Spring Boot con endpoint POST `/regisDev` que recibe y retorna un DTO con un campo `data` (String).

---

## 📁 Estructura del proyecto

```
regisDev/
├── pom.xml
└── src/main/
    ├── java/com/api/regisdev/
    │   ├── RegisDevApplication.java
    │   ├── controller/
    │   │   └── RegisDevController.java
    │   └── dto/
    │       └── RegisDevRequest.java
    └── resources/
        └── application.properties
```

---

## 🚀 Endpoint

**POST** `/regisDev`

**Request body:**
```json
{
  "data": "tu texto aquí"
}
```

**Response:**
```json
{
  "data": "tu texto aquí"
}
```

---

## 🔨 Compilar el JAR

### Requisitos locales
- Java 17+
- Maven 3.6+

### Comando
```bash
cd regisDev
mvn clean package -DskipTests
```

El JAR se genera en:
```
target/regisdev-1.0.0.jar
```

### Probar localmente
```bash
java -jar target/regisdev-1.0.0.jar
```

---

## ☁️ Subir y ejecutar en EC2

### 1. Subir el JAR a tu EC2 con SCP
```bash
scp -i tu-clave.pem target/regisdev-1.0.0.jar ec2-user@TU_IP_EC2:/home/ec2-user/
```
> Si usas Ubuntu en EC2 reemplaza `ec2-user` por `ubuntu`

### 2. Conectarte al EC2
```bash
ssh -i tu-clave.pem ec2-user@TU_IP_EC2
```

### 3. Instalar Java 17 en EC2 (si no lo tienes)
```bash
# Amazon Linux 2023 / Amazon Linux 2
sudo yum install java-17-amazon-corretto -y

# Ubuntu
sudo apt update && sudo apt install openjdk-17-jdk -y
```

### 4. Ejecutar el JAR
```bash
java -jar regisdev-1.0.0.jar
```

### 5. Ejecutar en background (para que no se detenga al cerrar SSH)
```bash
nohup java -jar regisdev-1.0.0.jar > app.log 2>&1 &
echo "PID: $!"
```

### 6. Abrir el puerto 8080 en EC2
En la consola de AWS > EC2 > Security Groups de tu instancia:
- Agrega una regla **Inbound**:
  - Tipo: Custom TCP
  - Puerto: 8080
  - Source: 0.0.0.0/0 (o tu IP si quieres restringir)

### 7. Probar el endpoint desde tu máquina
```bash
curl -X POST http://TU_IP_EC2:8080/regisDev \
  -H "Content-Type: application/json" \
  -d '{"data": "hola mundo"}'
```

---

## 🛑 Detener la app en EC2
```bash
# Buscar el proceso
ps aux | grep regisdev

# Matar el proceso con su PID
kill PID
```
