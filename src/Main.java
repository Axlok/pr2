import java.util.List;
public class Main {
    public static void main(String[] args){
        StringInput inp = new StringInput();
        WikipediaSearchClient search = new WikipediaSearchClient();
        ParsJson pars = new ParsJson();
        PrintWeb print = new PrintWeb();;
        String query = inp.text("Введите поисковый запрос:");

        try {
            String rawJson = search.Search(query);
            List<SearchResult> results = pars.SearchResult(rawJson);
            print.Print(query, results);
        } catch (Exception e) {
            System.out.println("Ошибка выполнения: " + e.getMessage());
        }
    }
}