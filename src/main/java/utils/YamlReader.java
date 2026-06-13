package utils;

import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.util.Map;

public class YamlReader {

    public static Map<String, Object> load(String fileName) {
        Yaml yaml = new Yaml();
        InputStream inputStream = YamlReader.class
                .getClassLoader()
                .getResourceAsStream(fileName);

        return yaml.load(inputStream);
    }
}
