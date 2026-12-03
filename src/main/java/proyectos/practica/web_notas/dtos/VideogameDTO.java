package proyectos.practica.web_notas.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import lombok.Data;
import proyectos.practica.web_notas.dtos.enums.GenreENUM;
import proyectos.practica.web_notas.dtos.enums.StatusENUM;

@Data
public class VideogameDTO {
	
	private Integer id;

	private String name;

	private String image;
	
	private String creator;
	
	private List<GenreENUM> genres;

	private StatusENUM status;

	private BigDecimal rating;
	
	private String comment;

	private LocalDate startDate;
	
	private LocalDate endDate;
	
	private Boolean favorite;

}
