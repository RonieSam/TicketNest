package com.ronie.ticketnest.movie;

import ch.qos.logback.core.util.Duration;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record MovieResponse(
		Long id,
		@NotEmpty
		String title,
		@NotEmpty
		Language language,
		@NotEmpty
		Genre genre,
		@NotNull
		Duration duration,
		@NotEmpty
		String posterUrl,
		@NotEmpty
		String certificate
) {

}

