package in.usermangement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import in.usermangement.entities.UserAccount;

@Controller
public class UserAccountController {

	@Autowired
	private UserAccountService service;
	
	@GetMapping("/")
	public String index(Model model) {
	
		model.addAttribute("user",new UserAccount());
		
		return "index";
  }
}
