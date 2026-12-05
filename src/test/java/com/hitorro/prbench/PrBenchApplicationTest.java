package com.hitorro.prbench;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:prbench-context;DB_CLOSE_DELAY=-1")
class PrBenchApplicationTest {

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void contextLoadsAndFlywayAppliedAllMigrations() {
        Integer applied = jdbc.queryForObject(
                "SELECT COUNT(*) FROM \"flyway_schema_history\" WHERE \"success\" = TRUE AND \"version\" IS NOT NULL",
                Integer.class);
        assertThat(applied).isEqualTo(5);
        assertThat(jdbc.queryForObject("SELECT COUNT(*) FROM exemplar_repos", Integer.class)).isNotNull();
    }
}
