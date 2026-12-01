package br.com.unilavras.gestaoprodutos.config;
import io.swagger.v3.oas.models.OpenAPI;import io.swagger.v3.oas.models.Components;import io.swagger.v3.oas.models.info.Info;import io.swagger.v3.oas.models.security.SecurityRequirement;import io.swagger.v3.oas.models.security.SecurityScheme;import org.springframework.context.annotation.Bean;import org.springframework.context.annotation.Configuration;
@Configuration public class OpenApiConfig {
 @Bean public OpenAPI api(){String scheme="bearerAuth";return new OpenAPI().info(new Info().title("API Gestão de Produtos").version("1.0.0").description("API REST para cadastro e gerenciamento de produtos e categorias, com autenticação JWT.")).components(new Components().addSecuritySchemes(scheme,new SecurityScheme().type(SecurityScheme.Type.HTTP).scheme("bearer").bearerFormat("JWT"))).addSecurityItem(new SecurityRequirement().addList(scheme));}
}
