package proyectos.practica.web_notas.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import lombok.Data;
import proyectos.practica.web_notas.dtos.enums.GenreENUM;
import proyectos.practica.web_notas.dtos.enums.StatusENUM;

@Data
public class SeriesDTO {

	private Integer id;

	private String name;

	private String image;
	
	private String director;

	private List<GenreENUM> genres;

	private StatusENUM status;

	private BigDecimal rating;

	private LocalDate startDate;
	
	private LocalDate endDate;
	
	private String comment;
	
	private Integer season;
	
	private Integer episode;

	private Boolean favorite;

}
