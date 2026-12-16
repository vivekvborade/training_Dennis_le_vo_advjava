import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import javax.sql.DataSource;

public class DatabaseConfig {

    private static final HikariDataSource dataSource;

    static {

        HikariConfig config = new HikariConfig();

        config.setJdbcUrl(
                "jdbc:postgresql://localhost:5432/students"
        );

        config.setUsername("postgres");

        config.setPassword("qwer");

        config.setMaximumPoolSize(10);

        config.setMinimumIdle(2);

        dataSource = new HikariDataSource(config);
    }

    public static DataSource getDataSource() {
        return dataSource;
    }

    public static void shutdown() {
        dataSource.close();
    }
}