package com.ronie.ticketnest.movie;

import ch.qos.logback.core.util.Duration;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;


@Entity
public class Movies {
	    @Id
	    @GeneratedValue
	    private Long id;
	    @NotEmpty
	    private String title;
	    @Enumerated(EnumType.STRING)
	    private Genre genre;

	    @Enumerated(EnumType.STRING)
	    private Language language;
	    @NotNull 
	    private int duration;
	    @NotEmpty
	    private String posterUrl;
	    @NotEmpty
	    private String certificate;
	    @NotNull
	    private double rating;
		public Movies(@NotEmpty String title, @NotEmpty Language language, @NotEmpty Genre genre,
				@NotNull int duration, @NotEmpty String posterUrl, @NotEmpty String certificate) {
			super();
			this.title = title;
			this.language = language;
			this.genre = genre;
			this.duration = duration;
			this.posterUrl = posterUrl;
			this.certificate = certificate;
			this.rating=0;
		}
		

		public double getRating() {
			return rating;
		}


		public void setRating(double rating) {
			this.rating = rating;
		}


		public Movies() {}
		public String getTitle() {
			return title;
		}
		public void setTitle(String title) {
			this.title = title;
		}
		public Language getLanguage() {
			return language;
		}
		public void setLanguage(Language language) {
			this.language = language;
		}
		public Genre getGenre() {
			return genre;
		}
		public void setGenre(Genre genre) {
			this.genre = genre;
		}
		public int getDuration() {
			return duration;
		}
		public void setDuration(int duration) {
			this.duration = duration;
		}
		public String getPosterUrl() {
			return posterUrl;
		}
		public void setPosterUrl(String posterUrl) {
			this.posterUrl = posterUrl;
		}
		public String getCertificate() {
			return certificate;
		}
		public void setCertificate(String certificate) {
			this.certificate = certificate;
		}
		public Long getId() {
			return id;
		}
	
}
