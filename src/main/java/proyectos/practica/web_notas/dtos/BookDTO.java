package proyectos.practica.web_notas.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import lombok.Data;
import proyectos.practica.web_notas.dtos.enums.GenreENUM;
import proyectos.practica.web_notas.dtos.enums.StatusENUM;

@Data
public class BookDTO {

	private Integer id;

	private String name;

	private String image;

	private String author;

	private List<GenreENUM> genres;

	private StatusENUM status;

	private BigDecimal rating;

	private String comment;

	private LocalDate addDate;

	private Boolean ended;

	private Boolean favorite;

	/*
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
*/
}
