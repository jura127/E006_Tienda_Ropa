# Tienda de ropa URBANA - Cliente

Este proyecto es la parte cliente (la página web) de la tienda de ropa URBANA. Está hecho con Spring Boot y Thymeleaf. No tiene base de datos propia, todo lo que enseña (prendas, categorías, tallas, stock y fotos) lo pide a la API REST de la tienda, así que si la API está apagada la web no muestra nada.

En este ejercicio hay que conectar el cliente a la API de producción y comprobar que todo va bien.

## Qué necesitas

- Java 17 o superior
- Eclipse con Spring Tools (así lo he hecho yo). Hace falta tener Lombok instalado, si no salen errores rojos en las clases del modelo
- La API de la tienda encendida
- Maven no hace falta instalarlo, el proyecto ya lo trae (`mvnw`)

## Configurar las direcciones de la API

Está en `src/main/resources/application.properties`. Hay que cambiar la IP, el puerto y el nombre de la API en todas las líneas. De momento están así:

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

Las que empiezan por `url.api` las usa el servidor del cliente. Las dos de `app.fotos` las usa directamente el navegador, por eso esa dirección tiene que abrirse también desde el ordenador donde estés mirando la web.

## Cómo abrirlo

1. Mira que la API funciona: abre en el navegador la dirección de `url.api.prendas` y tiene que salir el JSON con las prendas.
2. En Eclipse, importa la carpeta como proyecto Maven (`File > Import > Maven > Existing Maven Projects`) y espera a que termine de descargar las dependencias.
3. Abre la pestaña Boot Dashboard, busca `E006_Tienda_Ropa_Cliente` y dale al botón de arrancar. Si ya estaba arrancado, click derecho y `Restart`.
4. En la consola tiene que salir una línea con `Started E006TiendaRopaClienteApplication`. Ahí mismo pone el puerto, normalmente el 8080.
5. Abre `http://localhost:8080/` en el navegador (con el puerto que te haya salido en la consola).
6. Para pararlo, el cuadrado rojo de la consola o click derecho y `Stop` en el Boot Dashboard.

Si prefieres la terminal, desde la carpeta del proyecto vale con `mvnw spring-boot:run`.

## Cómo se usa

Arriba hay un menú con Hombre, Mujer, Niña, Niño y Unisex. En cada uno puedes buscar prendas por texto, categoría, talla y precio, y ordenarlas por popularidad, novedades o precio.

Para subir una foto pones el ID de la prenda, el orden (del 1 al 6) y eliges la imagen. Después le das a "Recargar catálogo" para verla.

## Si no salen las imágenes

- Mira que en `PrendaControlador` no se añada otra vez `urlFotos` al modelo, porque pisa el valor correcto que ya pone `ConfiguracionGlobal`.
- En `prendas.js` la imagen por defecto tiene que ser `img.dataset.default`, no `/img/default.png`.
- Pulsa F12, pestaña Network, y mira la dirección y el error de una foto que falle. Prueba esa misma dirección en otra pestaña.
- En la base de datos, la columna `url` de las fotos no puede empezar por `/`.
- Cada vez que cambies código o el `application.properties` hay que reiniciar la aplicación, y luego recargar el navegador con Ctrl+F5.

## Hecho con

Spring Boot, Thymeleaf, Lombok, Maven y Eclipse
