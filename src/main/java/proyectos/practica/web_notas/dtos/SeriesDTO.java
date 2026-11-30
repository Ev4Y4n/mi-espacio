package proyectos.practica.web_notas.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import proyectos.practica.web_notas.dtos.enums.GenreENUM;
import proyectos.practica.web_notas.dtos.enums.StatusENUM;

public class SeriesDTO {

	private Integer id;

	private String name;

	private String image;
	
	private String director;

	private List<GenreENUM> genres;

	private List<StatusENUM> status;

	private BigDecimal rating;

	private LocalDate addDate;
	
	private String comment;
	
	private Integer season;
	
	private Integer episode;

	private Boolean ended;
	
	private Boolean favorite;

}
