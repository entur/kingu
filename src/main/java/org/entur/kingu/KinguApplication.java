package org.entur.kingu;

import org.entur.kingu.model.StopPlace;
import org.entur.pubsub.base.config.GooglePubSubConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Import;
import org.springframework.data.jpa.convert.threeten.Jsr310JpaConverters;

/**
 * Jsr310JpaConverters stores Instant columns as JVM-local time, which is how Tiamat writes them. Without it,
 * Hibernate reads them as UTC and every exported timestamp is 1-2 hours late.
 */
@SpringBootApplication
@EntityScan(basePackageClasses = {StopPlace.class, Jsr310JpaConverters.class})
@Import({GooglePubSubConfig.class})
public class KinguApplication {

	public static void main(String[] args) {
		SpringApplication.run(KinguApplication.class, args);
	}

}
