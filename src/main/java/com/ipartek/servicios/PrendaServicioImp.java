package com.ipartek.servicios;

import java.math.BigDecimal;
import java.net.URI;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

import com.ipartek.modelo.Prenda;

@Service
public class PrendaServicioImp implements PrendaServicio {

	@Value("${url.api.prendas}")
	private String URL;
	private RestClient restClient = RestClient.create();

	@Override
	public ResponseEntity<?> buscar(Integer genero, Integer categoria, Integer talla, BigDecimal precioMin,
			BigDecimal precioMax, String texto, String orden) {

		String ordenarPor = orden;
		String direccion = "asc";

		if ("precio_asc".equalsIgnoreCase(orden)) {
			ordenarPor = "precio";
			direccion = "asc";
		} else if ("precio_desc".equalsIgnoreCase(orden)) {
			ordenarPor = "precio";
			direccion = "desc";
		} else if ("creacion".equalsIgnoreCase(orden)) {
			ordenarPor = "fechaSalida";
			direccion = "desc";
		} else if ("popularidad".equalsIgnoreCase(orden)) {
			ordenarPor = "visitas";
			direccion = "desc";
		}

		URI uri = UriComponentsBuilder.fromUriString(URL + "/buscar")
				.queryParamIfPresent("generoId", Optional.ofNullable(genero))
				.queryParamIfPresent("categoriaId", Optional.ofNullable(categoria))
				.queryParamIfPresent("tallaId", Optional.ofNullable(talla))
				.queryParamIfPresent("precioMin", Optional.ofNullable(precioMin))
				.queryParamIfPresent("precioMax", Optional.ofNullable(precioMax))
				.queryParamIfPresent("texto", Optional.ofNullable(texto).filter(s -> !s.isBlank()))
				.queryParamIfPresent("ordenarPor", Optional.ofNullable(ordenarPor))
				.queryParamIfPresent("direccion", Optional.ofNullable(direccion))
				.build().encode().toUri();

		return restClient.get().uri(uri).retrieve().toEntity(Prenda[].class);
	}
}