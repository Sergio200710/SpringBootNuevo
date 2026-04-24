package com.DAM.DAM1.Dominio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "bd_peliculas")
public class Pelicula {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 100)
    @NotBlank(message = "El título es obligatorio")
    @Size(max = 100, message = "El título no puede superar los 100 caracteres")
    private String titulo;
    @NotBlank(message = "El director no puede estar vacío")
    @Size(min = 3, message = "El nombre del director debe tener al menos 3 caracteres")
    private String director;
    private String genero;
    @Min(value = 1895, message = "El año no puede ser inferior a 1895")
    @Max(value = 2030, message = "El año no puede ser superior a 2030")
    private int anio;
    private Double recaudacion;
    @Transient
    private String categoriaVisual;
}