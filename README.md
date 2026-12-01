# Tienda de ropa URBANA - Cliente

Este proyecto es el cliente web de la tienda de ropa. Está hecho con Spring Boot y Thymeleaf y no tiene base de datos propia: todos los datos (prendas, categorías, tallas, stock y fotos) los pide a la API REST de la tienda.

La idea del ejercicio es desplegar la API en un Tomcat 11 (la llamamos "API Producción"), conectar este cliente a ella y después instalar el cliente en otro Tomcat, en otro ordenador.

## Qué necesitas

- Java 17 o superior
- Apache Tomcat 11
- La API de la tienda desplegada y funcionando
- Maven (viene incluido con el proyecto, se usa con `mvnw`)

## Configurar las direcciones de la API

Se hace en `src/main/resources/application.properties`. Hay que poner la IP, el puerto y el nombre de la API en todas las direcciones. Ahora mismo están así:

```
url.api.prendas=http://192.168.0.40:8082/API_TIENDA_ROPA/api/v1/prendas
url.api.generos=http://192.168.0.40:8082/API_TIENDA_ROPA/api/v1/generos
url.api.categorias=http://192.168.0.40:8082/API_TIENDA_ROPA/api/v1/categorias
url.api.tallas=http://192.168.0.40:8082/API_TIENDA_ROPA/api/v1/tallas
url.api.stocks=http://192.168.0.40:8082/API_TIENDA_ROPA/api/v1/stocks
url.api.fotos=http://192.168.0.40:8082/API_TIENDA_ROPA/api/v1/fotos

app.fotos.base-url=http://192.168.0.40:8082/API_TIENDA_ROPA/img/
app.fotos.upload-url=http://192.168.0.40:8082/API_TIENDA_ROPA/api/v1/fotos/upload
```

Las de `url.api` las usa el servidor del cliente. Las dos de `app.fotos` las usa el navegador directamente, así que esa dirección tiene que poder abrirse desde el ordenador de quien mira la web.

## Pasos para desplegar

### 1. La API en Tomcat 11

1. Genera el `.war` de la API con `mvnw clean package`.
2. Copia el `.war` a la carpeta `webapps` de Tomcat.
3. Arranca Tomcat con `bin/startup.bat` (o `startup.sh` en Linux).
4. Mira `logs/catalina` por si hay errores.
5. Prueba en el navegador `http://IP:8080/NOMBRE_DEL_WAR/api/v1/prendas`. Tiene que salir el JSON con las prendas.
6. Prueba también una foto: `http://IP:8080/NOMBRE_DEL_WAR/img/archivo.jpg`.

El nombre del `.war` es lo que va después del puerto en la dirección.

### 2. El cliente apuntando a la API

1. Cambia las direcciones del `application.properties` por las de la API de producción.
2. Genera el `.war` con `mvnw clean package`. Sale en `target/tienda-cliente.war`.
3. Cópialo a `webapps` de un Tomcat, arranca y abre `http://localhost:8080/tienda-cliente/`.
4. Comprueba que salen las prendas, que los filtros funcionan y que se ven las fotos.
5. Si algo falla, corrige, vuelve a generar el `.war` y a copiarlo.

### 3. El cliente en el otro ordenador

1. Instala Java y Tomcat 11 en el otro ordenador.
2. Copia `tienda-cliente.war` a su `webapps` y arranca Tomcat.
3. Abre `http://IP_DEL_OTRO_ORDENADOR:8080/tienda-cliente/` desde un navegador.
4. Si no carga, revisa que el puerto 8080 esté abierto en el firewall de los dos ordenadores.

## Cómo se usa

Arriba está el menú con Hombre, Mujer, Niña, Niño y Unisex. Dentro de cada uno se pueden filtrar las prendas por texto, categoría, talla y precio, y ordenarlas por popularidad, novedades o precio.

Para subir una foto hay que poner el ID de la prenda, el orden (de 1 a 6) y elegir la imagen. Después se pulsa "Recargar catálogo" para verla.

## Si no salen las imágenes

- Comprobar que en `PrendaControlador` no se vuelve a añadir `urlFotos` al modelo, porque pisa el valor bueno que pone `ConfiguracionGlobal`.
- En `prendas.js` la imagen por defecto tiene que ser `img.dataset.default`, no `/img/default.png`.
- Abrir F12, pestaña Network, y mirar la dirección y el error de una foto que falle.
- En la tabla de fotos de la base de datos, la columna `url` no debe empezar por `/`.
- Después de cualquier cambio hay que volver a generar el `.war` y copiarlo a Tomcat.

## Hecho con

Spring Boot, Thymeleaf, Maven y Tomcat 11.
