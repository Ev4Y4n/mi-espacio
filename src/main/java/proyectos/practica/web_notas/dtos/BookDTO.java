package proyectos.practica.web_notas.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import proyectos.practica.web_notas.dtos.enums.GenreENUM;
import proyectos.practica.web_notas.dtos.enums.StatusENUM;

public class BookDTO {

	private Integer id;

	private String name;
	
	private String image;
	
	private String author;
	
    private List<GenreENUM> genres;
    
    private List<StatusENUM> status;

	private BigDecimal rating;
	
	private String comment;
	
	private LocalDate addDate;
	
	private Boolean ended;
	
	private Boolean favorite;

}
