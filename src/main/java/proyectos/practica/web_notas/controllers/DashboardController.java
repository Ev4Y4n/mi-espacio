package proyectos.practica.web_notas.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;

import proyectos.practica.web_notas.dtos.BookDTO;
import proyectos.practica.web_notas.dtos.MovieDTO;
import proyectos.practica.web_notas.dtos.SeriesDTO;
import proyectos.practica.web_notas.dtos.VideogameDTO;
import proyectos.practica.web_notas.dtos.enums.GenreENUM;
import proyectos.practica.web_notas.dtos.enums.StatusENUM;

@Controller
@RequestMapping("")
public class DashboardController {
	
	@GetMapping("/welcome")
	public String welcome(Model model) {
		model.addAttribute("homePage");
		return "dashboard/dashboard";
	}
	
	@GetMapping("/collections")
	public String collections(Model model) {
		model.addAttribute("collectionsPage");
		return "collections/collections";
	}
	
	@GetMapping("/favorites")
	public String favorites(Model model) {
		model.addAttribute("favoritesPage");
		return "favorites/favorites";
	}
	
	@GetMapping("/statistics")
	public String statistics(Model model) {
		model.addAttribute("statisticsPage");
		return "statistics/statistics";
	}
	
	@GetMapping("/items/new/{type}")
	public String newItemForm(@PathVariable String type, Model model) {
		model.addAttribute("statuses", StatusENUM.values());
		model.addAttribute("genres", GenreENUM.values());
		switch (type) {
			case "book":
				model.addAttribute("book", new BookDTO());
				return "dashboard/modals/forms/new-book-form :: new-book-form";
			case "movie":
				model.addAttribute("movie", new MovieDTO());
				return "dashboard/modals/forms/new-movie-form :: new-movie-form";
			case "series":
				model.addAttribute("series", new SeriesDTO());
				return "dashboard/modals/forms/new-series-form :: new-series-form";
			case "videogame":
				model.addAttribute("videogame", new VideogameDTO());
				return "dashboard/modals/forms/new-videogame-form :: new-videogame-form";
			default:
				throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
	}

}
