package com.kaushik.hackerearth.api.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * @author vikash
 *
 */
@Configuration
@EnableJpaRepositories("com.kaushik.hackerearth.api.dataaccess")
@EntityScan("com.kaushik.hackerearth.api.dataaccess")
public class JpaConfig {
	/**
	 * Configuration to return the AuditorAware<String> bean which will be used for
	 * auditing JPA entities
	 * 
	 * @return implementation of AuditorAware<String> type
	 */
	@Bean
	public AuditorAware<String> auditorAware() {
		return () -> "app";
	}
}