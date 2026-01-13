package springAi.Service;

import java.util.Map;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;

@Service
public class RecipeService {

	private final ChatModel chatModel;

	public RecipeService(ChatModel chatModel) {
		this.chatModel = chatModel;
	}

	public String createRecipe(String ingredients, String cuisine, String restrictions) {

		var template = """
				I want create a recipe using the follwing ingredients: {ingredients}
				the cuisine type I prefer is {cuisine}
				Please consider the following diatary restrictions: {restrictions}
				Please provide me with a detailed recipe including title, list of ingredients, and cookings instructions
				""";

		PromptTemplate promptTemplate = new PromptTemplate(template);
		Map<String, Object> params = Map.of(
				"ingredients", ingredients,
				"cuisine", cuisine,
				"restrictions", restrictions);

		Prompt prompt = promptTemplate.create(params);

		return chatModel.call(prompt).getResult().getOutput().getText();
	}

}
