# Tienda de ropa URBANA - Cliente

Este proyecto es el cliente web de la tienda de ropa. Está hecho con Spring Boot y Thymeleaf y no tiene base de datos propia: todos los datos (prendas, categorías, tallas, stock y fotos) los pide a la API REST de la tienda.

La idea del ejercicio es conectar este cliente a la API de producción y comprobar que todo funciona bien.

## Qué necesitas

- Java 17 o superior
- La API de la tienda funcionando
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

## Cómo abrirlo

1. Comprueba que la API está funcionando abriendo en el navegador la dirección de `url.api.prendas`. Tiene que salir el JSON con las prendas.
2. Abre una terminal en la carpeta del proyecto y escribe `mvnw spring-boot:run` (en Linux o Mac `./mvnw spring-boot:run`).
3. Espera a que en la consola salga `Started E006TiendaRopaClienteApplication`.
4. Abre `http://localhost:8080/` en el navegador.
5. Para pararlo, `Ctrl + C` en la terminal.

## Cómo se usa

Arriba está el menú con Hombre, Mujer, Niña, Niño y Unisex. Dentro de cada uno se pueden filtrar las prendas por texto, categoría, talla y precio, y ordenarlas por popularidad, novedades o precio.

Para subir una foto hay que poner el ID de la prenda, el orden (de 1 a 6) y elegir la imagen. Después se pulsa "Recargar catálogo" para verla.

## Si no salen las imágenes

- Comprobar que en `PrendaControlador` no se vuelve a añadir `urlFotos` al modelo, porque pisa el valor bueno que pone `ConfiguracionGlobal`.
- En `prendas.js` la imagen por defecto tiene que ser `img.dataset.default`, no `/img/default.png`.
- Abrir F12, pestaña Network, y mirar la dirección y el error de una foto que falle.
- En la tabla de fotos de la base de datos, la columna `url` no debe empezar por `/`.
- Después de cualquier cambio hay que parar la aplicación y volver a arrancarla.

## Hecho con

Spring Boot, Thymeleaf, Maven
