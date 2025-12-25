package ru.astondevs.mycare.converter;

import static ru.astondevs.mycare.constant.yaml.YamlConstant.PATH;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.stereotype.Component;
import org.yaml.snakeyaml.Yaml;

/**
 * Класс для работы с Yaml файлами
 * 
 * @author Artem Kondratovich
 */
@Component
public class YamlParser {

    private static final String YAML_HOST_FIELD_NAME = "host";
    private static final String YAML_CLIENT_ID_FIELD_NAME = "client_id";
    private static final String YAML_CLIENT_SECRET_FIELD_NAME = "client_secret";

    /**
     * Представление значений из yaml файла
     */
    private HashMap<String, LinkedHashMap<String, String>> yamlData;

    public YamlParser() {
        Yaml yaml = new Yaml();

        try (InputStream inputStream = new FileInputStream(PATH)) {
            yamlData = yaml.load(inputStream);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Метод получения хоста микросервиса
     * @param microserviceName имя микросервиса
     * @return String искомое значение
     */
    public String getHost(String microserviceName) {
        return getValueFromYaml(microserviceName, YAML_HOST_FIELD_NAME);
    }

    /**
     * Метод получения идентификатора микросервиса
     * @param microserviceName имя микросервиса
     * @return String искомое значение
     */
    public String getClientId(String microserviceName) {
        return getValueFromYaml(microserviceName, YAML_CLIENT_ID_FIELD_NAME);
    }

    /**
     * Метод получения секретного кода микросервиса
     * @param microserviceName имя микросервиса
     * @return String искомое значение
     */
    public String getClientSecret(String microserviceName) {
        return getValueFromYaml(microserviceName, YAML_CLIENT_SECRET_FIELD_NAME);
    }

    /**
     * Метод получения значения из yamlData
     * @param microserviceName имя микросервиса
     * @param YAML_FIELD имя поля для получения данных
     * @return String искомое значение
     */
    private String getValueFromYaml(String microserviceName, final String YAML_FIELD) {
        for(Map.Entry<String, LinkedHashMap<String, String>> entry: yamlData.entrySet()) {
            if(entry.getKey().equals(microserviceName)) {
                HashMap<String, String> map = entry.getValue();
                return map.get(YAML_FIELD);
            }
        }
        return null;
    }
}
