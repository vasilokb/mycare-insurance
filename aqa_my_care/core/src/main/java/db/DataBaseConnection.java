package db;

import com.fasterxml.jackson.databind.ObjectMapper;
import configuration.model.DatabaseConfigModel;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.DefaultResourceLoader;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class DataBaseConnection {

    private static DataBaseConnection instance; //хранит единственный экземпляр класса

    // метод, который возвращает единственный экземпляр класса DataBaseConnection
    // реализуя паттерн Singleton использованием двойной блокировки
    public static DataBaseConnection getInstance() {
        if (instance == null) {
            synchronized (DataBaseConnection.class) {
                if (instance == null) {
                    instance = new DataBaseConnection();
                }
            }
        }
        return instance;
    }

    // а этот метод устанавливает соединение с
    // базой данных
    public Connection getConnection() {
        Connection connection = null;
        // загружает конфигурацию базы данных из JSON-файла
        DatabaseConfigModel config = getDatabaseConfiguration();
        try {
            //DriverManager.getConnection() - для создания соединения с базой данных
            // используя параметры из загруженной конфигурации
            connection = DriverManager.getConnection(config.getUrl(), config.getUser(), config.getPassword());
        } catch (SQLException e) {
            log.info("Ошибка подключения к БД: {}", e.getMessage());
        }

        return connection;
    }

    @SneakyThrows
    // создатся метод с типом DatabaseConfigModel и возвращается уже
    // десериализованный DatabaseConfigModel
    private static DatabaseConfigModel getDatabaseConfiguration() {
        //readValue -  метод  для десериализации
        return new ObjectMapper().readValue(new DefaultResourceLoader() // DefaultResourceLoader - класс, который предоставляет возможность загружать ресурсы
                .getResource("classpath:/db/db.json") // принимает входной поток данных
                .getInputStream(), DatabaseConfigModel.class); // и класс в который нужно преобразовать данные
    }
}
