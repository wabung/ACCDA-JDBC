package models;

public class Film {
	int film_id;
	String title;
	int release_year;
	
	public Film(int film_id, String title, int release_year) {
		this.film_id = film_id;
		this.title = title;
		this.release_year = release_year;
	}

	public int getFilm_id() {
		return film_id;
	}

	public void setFilm_id(int film_id) {
		this.film_id = film_id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getRelease_year() {
		return release_year;
	}

	public void setRelease_year(int release_year) {
		this.release_year = release_year;
	}
	
}
