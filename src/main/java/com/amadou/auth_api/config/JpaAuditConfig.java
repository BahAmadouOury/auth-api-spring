package com.amadou.auth_api.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

//Cette configuration permet à Spring de remplir automatiquement
// createdAt et updatedAt lors des insertions et des mises à jour.
@Configuration
@EnableJpaAuditing
public class JpaAuditConfig {
}