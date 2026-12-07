import java.util.List;

public class WikiRespone {
    private QueryData query;
    public QueryData GetQuery(){
        return query;
    }
    public static class QueryData{
        private List<SearchResult> search;
        public List<SearchResult> GetSearch(){
            return search;
        }
    }

}
