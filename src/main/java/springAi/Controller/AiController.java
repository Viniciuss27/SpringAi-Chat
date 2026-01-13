package springAi.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import springAi.Service.ChatService;
import springAi.Service.RecipeService;

@RestController
public class AiController {

	private final ChatService chatService;
	private final RecipeService recipe;

	public AiController(ChatService service, RecipeService recipe) {
		this.chatService = service;
		this.recipe = recipe;
	}
	
	@GetMapping("ask-ai")
	public String getResponse(@RequestParam String prompt) {
		return chatService.getResponse(prompt);
	}
	
	@GetMapping("ask-ai-options")
	public String getResponseWithOptions(@RequestParam String prompt) {
		return chatService.getResponseWithOptions(prompt);
	}
	
	@GetMapping("recipe")
	public String recipeCreator(@RequestParam String ingredients,
			@RequestParam(defaultValue = "any" ) String cuisine,
			@RequestParam(defaultValue = "none" ) String restrictions) {// caso não passe, parâmetro fica vazio
		
		return recipe.createRecipe(ingredients, cuisine, restrictions);
	}
}
