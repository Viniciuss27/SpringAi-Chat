package springAi.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import springAi.Service.ChatService;

@RestController
public class AiController {

	private ChatService service;

	public AiController(ChatService service) {
		this.service = service;
	}
	
	@GetMapping("ask-ai")
	public String getResponse(@RequestParam String prompt) {
		return service.getResponse(prompt);
	}
}
