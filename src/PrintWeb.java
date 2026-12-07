import javax.naming.directory.SearchResult;
import java.util.List;
public class PrintWeb {
    public void Print(String query, List<SearchResult> result){
        if(result == null || result.isEmpty()){
            System.out.println("Путсо");
        }
        return;

        for(int i =0; i < 10; i++){
            SearchResult item = result.get(i);


        }
    }
}
