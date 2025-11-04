package IHelper;

import java.time.Duration;

public interface IWebDriver {

	void get(String url);

	void to(String url);

	void forward();

	void back();

	void refresh();

	void quit();

	String getTitle();

	String getCurrentUrl();

	void maximize();

	void minimize();

	void fullscreen();

	void implicitlyWait(Duration duration);

	void pageLoadTimeout(Duration duration);

	void deleteAllCookies();

}
