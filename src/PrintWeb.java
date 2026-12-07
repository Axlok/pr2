import java.util.List;
public class PrintWeb {
    public void Print(String query, List<SearchResult> result){
        if(result == null || result.isEmpty()){
            System.out.println("Путсо");
            return;
        }
        int limit = Math.min(10, result.size());
        for (int i = 0; i < limit; i++){
            SearchResult item = result.get(i);
            System.out.printf("%d. %s (ID: %d)%n", i + 1, item.getTitle(), item.getPageid());

        }
    }
}
