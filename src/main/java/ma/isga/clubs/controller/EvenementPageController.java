package ma.isga.clubs.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/evenements")
public class EvenementPageController {

	@GetMapping("/nouveau")
	public String nouveau() {
		return "evenements/nouveau";
	}

}
