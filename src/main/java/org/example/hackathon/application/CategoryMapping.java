package org.example.hackathon.application;

import java.util.HashMap;
import java.util.Map;

public class CategoryMapping {
    public static final Map<String, String> GRADE_MAPPING = new HashMap<>();
    public static final Map<String, String> CATEGORY_MAPPING = new HashMap<>();
    public static final Map<String, String> TYPE_MAPPING = new HashMap<>();

    static {
        GRADE_MAPPING.put("Джуниор", "junior");
        GRADE_MAPPING.put("Миддл", "middle");
        GRADE_MAPPING.put("Сениор", "senior");

        CATEGORY_MAPPING.put("Языки программирования", "langs");
        CATEGORY_MAPPING.put("Софт скиллы", "softs");
        CATEGORY_MAPPING.put("Мотивация и карьера", "motivation");
        CATEGORY_MAPPING.put("Дизайн", "design");
        CATEGORY_MAPPING.put("Сетевые технологии", "networks");
        CATEGORY_MAPPING.put("Архитектура", "architecture");
        CATEGORY_MAPPING.put("Алгоритмы и структуры данных", "algo");

        TYPE_MAPPING.put("Java", "java");
        TYPE_MAPPING.put("Python", "python");
        TYPE_MAPPING.put("C", "c");
        TYPE_MAPPING.put("C++", "cpusplus");
        TYPE_MAPPING.put("C#", "csharp");
        TYPE_MAPPING.put("Go", "go");
        TYPE_MAPPING.put("JavaScript", "js");

        TYPE_MAPPING.put("Работа в команде", "team");
        TYPE_MAPPING.put("Конфликты", "conflicts");
        TYPE_MAPPING.put("Коммуникация", "communications");
        TYPE_MAPPING.put("Тайм-менеджмент", "time");
        TYPE_MAPPING.put("Лидерство", "lead");
        TYPE_MAPPING.put("Инициатива", "initiative");

        TYPE_MAPPING.put("О компании", "company");
        TYPE_MAPPING.put("О себе", "yourself");

        TYPE_MAPPING.put("Figma", "figma");
        TYPE_MAPPING.put("PhotoShop", "ps");
        TYPE_MAPPING.put("Adobe Illustrator", "illustrator");
        TYPE_MAPPING.put("UX", "ux");
        TYPE_MAPPING.put("UI", "ui");

        TYPE_MAPPING.put("Протоколы", "protocols");
        TYPE_MAPPING.put("Модели", "standarts");
        TYPE_MAPPING.put("Устройства", "hardware");
        TYPE_MAPPING.put("Системы хранения данных", "storage");

        TYPE_MAPPING.put("API", "api");
        TYPE_MAPPING.put("DWNH", "dwnh");
        TYPE_MAPPING.put("Базы данных", "db");
        TYPE_MAPPING.put("Облачные технологии", "cloud");
        TYPE_MAPPING.put("Управление данными", "dataman");

        TYPE_MAPPING.put("Основные структуры данных", "structures");
        TYPE_MAPPING.put("Алгоритмы поиска", "search");
        TYPE_MAPPING.put("Алгоритмы сортировки", "sort");
        TYPE_MAPPING.put("Анализ сложности", "complexity");
        TYPE_MAPPING.put("Логические задачи", "logic");
    }
}
