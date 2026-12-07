import java.awt.Desktop;
import java.net.URI;

public class Brow {

    public void openArticleById(int pageId) {
        if (pageId <= 0) {
            return;
        }
        String url = "https://ru.wikipedia.org/?curid=" + pageId;
        openUrl(url);
    }

    public void openUrl(String url) {
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(URI.create(url));
            } else {
                System.out.println("Открытие браузера не поддерживается. Ссылка: " + url);
            }
        } catch (Exception e) {
            System.out.println("Не удалось открыть браузер: " + e.getMessage());
        }
    }
}