/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.yaml.homework.main;

import java.util.List;
import java.util.Scanner;

/**
 *
 * @author zubbo
 */
public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введите путь к YAML-файлу: ");
            String filePath = scanner.nextLine().trim();
            List<Participant> dancers = YamlReader.readParticipantsFromYaml(filePath);
            
            if (dancers.isEmpty()) {
                System.out.println("Список танцоров пуст!");
                return;
            }
            
            System.out.println("Successfully loaded " + dancers.size() + " dancers\n");
            
            Carnaval carnaval = new Carnaval();
            carnaval.addAllParticipants(dancers);
           
            carnaval.dance();
            
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
