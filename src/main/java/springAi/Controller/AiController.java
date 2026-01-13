package springAi.Controller;

import java.util.List;

import org.springframework.ai.image.ImageResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import springAi.Service.ChatService;
import springAi.Service.ImageService;
import springAi.Service.RecipeService;

@RestController
public class AiController {

	private final ChatService chat;
	private final RecipeService recipe;
	private final ImageService image;

	public AiController(ChatService chat, RecipeService recipe, ImageService image) {
		this.chat = chat;
		this.recipe = recipe;
		this.image = image;
	}
	
	@GetMapping("chat")
	public String getResponse(@RequestParam String prompt) {
		return chat.getResponse(prompt);
	}
	
	@GetMapping("chat-options")
	public String getResponseWithOptions(@RequestParam String prompt) {
		return chat.getResponseWithOptions(prompt);
	}
	
	@GetMapping("recipe")
	public String recipeCreator(@RequestParam String ingredients,
			@RequestParam(defaultValue = "any" ) String cuisine,
			@RequestParam(defaultValue = "none" ) String restrictions) {// caso não passe, parâmetro fica vazio
		
		return recipe.createRecipe(ingredients, cuisine, restrictions);
	}
	
	@GetMapping("image")
	public List<String> generateImage(@RequestParam String prompt,
			@RequestParam(defaultValue = "hd" ) String quality,
			@RequestParam(defaultValue = "1" ) Integer n,
			@RequestParam(defaultValue = "1024" ) Integer height,
			@RequestParam(defaultValue = "1024" ) Integer width) {
		
		 ImageResponse response = image.generateImage(prompt, quality, n, height, width);
		 List<String> imageUrls = response.getResults().stream()
		 .map(result -> result.getOutput().getUrl())
		 .toList();
		 return imageUrls;
	}
}
