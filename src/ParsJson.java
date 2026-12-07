import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import javax.naming.directory.SearchResult;
import java.util.Collections;
import java.util.List;

public class ParsJson {
    private final Gson gson = new Gson();

    public List<SearchResult> SearchResult(String Json) {
        if (Json == null || Json.isBlank()) {
            return Collections.emptyList();
        }
        try {
            WikiRespone result = gson.fromJson(Json, WikiRespone.class);
            if (result == null || result.GetQuery() == null || result.GetQuery().GetSearch() == null) {
                return Collections.emptyList();
            }
            return result.GetQuery().GetSearch();
        } catch (JsonSyntaxException e) {
            throw new IllegalArgumentException("Щшибка", e);
        }
    }
}
