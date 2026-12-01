package pi.senai.evo_game.config;

import javax.sql.DataSource;

import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DatabaseConfig {

    @Bean
    DataSource dataSource() {
        return DataSourceBuilder.create()
                .url(System.getenv("POSTGRES_URL"))
                .username(System.getenv("POSTGRES_USER"))
                .password(System.getenv("POSTGRES_PASSWORD"))
                .build();
    }
}
