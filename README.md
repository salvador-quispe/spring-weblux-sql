# Salvador Quispe - Spring Boot MongoDB API

API REST con Spring Boot 4.0.3 y MongoDB Atlas para gestión de teléfonos móviles.

## Configuración

- **Base de datos**: MongoDB Atlas
- **Database**: 29_salvador_quispe
- **Colección**: telefonos
- **Puerto**: 8082

## Ejecutar

```bash
mvn clean install
mvn spring-boot:run
```

## Swagger UI

Documentación interactiva: **http://localhost:8082/swagger-ui.html**

## Endpoints

### Teléfonos

- `GET /telefonos` - Todos los teléfonos
- `GET /telefonos/{id}` - Por ID
- `GET /telefonos/buscar?nombre={nombre}` - Buscar por nombre
- `GET /telefonos/activos` - Solo activos
- `GET /telefonos/marca/{marca}` - Por marca
- `GET /telefonos/sistema/{sistemaOperativo}` - Por sistema operativo
- `GET /telefonos/5g` - Solo con 5G
- `GET /telefonos/precio?min={min}&max={max}` - Por rango de precio
- `GET /telefonos/ram/{ramGb}` - RAM mínima
- `GET /telefonos/almacenamiento/{almacenamientoGb}` - Almacenamiento mínimo
- `POST /telefonos` - Crear
- `PUT /telefonos/{id}` - Actualizar
- `DELETE /telefonos/{id}` - Eliminar
- `PATCH /telefonos/{id}/desactivar` - Desactivar

## Ejemplo JSON

```json
{
  "nombre": "iPhone 15 Pro Max",
  "marca": "Apple",
  "modelo": "iPhone 15 Pro Max",
  "almacenamientoGb": 512,
  "ramGb": 8,
  "color": "Titanio Negro",
  "precio": 1599.99,
  "stock": 25,
  "pantallaPulgadas": 6.7,
  "camaraMp": 48,
  "bateriaMah": 4442,
  "sistemaOperativo": "iOS",
  "es5g": true,
  "fechaLanzamiento": "2023-09-22T00:00:00"
}
```

