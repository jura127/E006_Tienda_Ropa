package com.ipartek.modelo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Foto {
	private Integer id;
	private String url;
	private Integer orden; 
}