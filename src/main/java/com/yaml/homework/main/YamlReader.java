/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.yaml.homework.main;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.yaml.snakeyaml.Yaml;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 *
 * @author zubbo
 */
public class YamlReader {
    public static List<Participant> readParticipantsFromYaml(String filepath) {      
        try {
            Yaml yaml = new Yaml();
            InputStream inputStream = null;
            
            File file = new File(filepath);
            if (file.exists()) {
                System.out.println("Загрузка из файла: " + file.getAbsolutePath());
                inputStream = new FileInputStream(file);
            } else {
                System.out.println("Файл не найден, ищем в resources: " + filepath);
                inputStream = YamlReader.class.getClassLoader()
                        .getResourceAsStream(filepath);
            }
            
            if (inputStream == null) {
                throw new RuntimeException("Файл " + filepath + " не найден!");
            }
           
            Map<String, List<Map<String, String>>> data = yaml.load(inputStream);
            
            if (data == null || !data.containsKey("participants")) {
                throw new RuntimeException("Неверный формат YAML: отсутствует ключ 'participants'");
            }
            
            List<Map<String, String>> participantsData = data.get("participants");
           
            List<Participant> participants = new ArrayList<>();
            for (Map<String, String> p : participantsData) {
                String name = p.get("name");
                String style = p.get("style");
                participants.add(new Participant(name, style));
            }
            
            inputStream.close();
            return participants;
            
        } catch (IOException | RuntimeException e) {
            System.out.println("Ошибка при чтении YAML файла: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
