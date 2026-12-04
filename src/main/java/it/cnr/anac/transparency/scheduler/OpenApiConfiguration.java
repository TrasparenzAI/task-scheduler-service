package it.cnr.anac.transparency.scheduler;

import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.info.BuildProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.security.SecuritySchemes;

/**
 * Configurazione dei parametri generali della documentazione tramite OpenAPI.
 *
 * @author Cristian Lucchesi
 */
@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "Task Scheduler Service OpenAPI",
        description = "OpenAPI per task-scheduler-service")
    )
@SecuritySchemes(value = {
    @SecurityScheme(
        name = "bearer_authentication",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        scheme = "bearer")
})
public class OpenApiConfiguration {

  public static final String BEARER_AUTHENTICATION = "Bearer Authentication";

  /**
   * Imposta la versione della documentazione OpenAPI con quella del progetto, letta dal
   * build-info generato dallo spring-boot-maven-plugin (META-INF/build-info.properties).
   */
  @Bean
  OpenApiCustomizer versionOpenApiCustomizer(ObjectProvider<BuildProperties> buildProperties) {
    return openApi -> buildProperties.ifAvailable(
        build -> openApi.getInfo().setVersion(build.getVersion()));
  }

}