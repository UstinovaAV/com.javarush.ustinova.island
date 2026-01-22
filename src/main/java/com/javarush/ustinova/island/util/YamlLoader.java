package com.javarush.ustinova.island.util;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;

import java.io.InputStream;

public class YamlLoader {
    public static <T> T loadYaml(String path, Class<T> clazz) {
        Yaml yaml = new Yaml(new Constructor(clazz));
        InputStream inputStream = YamlLoader.class.getClassLoader().getResourceAsStream(path);
        if (inputStream == null) {
            throw new IllegalArgumentException("Файл не найден: " + path);
        }
        return yaml.load(inputStream);
    }
}
