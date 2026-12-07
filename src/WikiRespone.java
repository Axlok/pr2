import javax.naming.directory.SearchResult;
import java.util.List;

public class WikiRespone {
    private QueryData query;
    public QueryData GetQuery(){
        return query;
    }
    public static class QueryData{
        private List<SearchResult> searrch;
        public List<SearchResult> GetSearch(){
            return searrch;
        }
    }

}
