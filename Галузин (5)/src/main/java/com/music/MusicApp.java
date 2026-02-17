package com.music;

import java.util.List;

/**
 * Главный класс консольного приложения для работы с музыкальными композициями
 * Демонстрирует использование всех возможностей системы
 */
public class MusicApp {
    
    public static void main(String[] args) {
        System.out.println("=== Система управления музыкальными композициями ===\n");
        
        // Создание различных музыкальных композиций
        // Демонстрация полиморфизма - использование интерфейса MusicComposition
        MusicComposition song1 = new Song("Bohemian Rhapsody", "Queen", 355, "Rock", 
                                          "Freddie Mercury", true);
        MusicComposition song2 = new Song("Imagine", "John Lennon", 183, "Pop", 
                                          "John Lennon", true);
        MusicComposition song3 = new Song("Stairway to Heaven", "Led Zeppelin", 482, "Rock", 
                                          "Robert Plant", true);
        
        MusicComposition instrumental1 = new InstrumentalComposition("Moonlight Sonata", 
                                                                    "Ludwig van Beethoven", 
                                                                    900, "Classical", 
                                                                    "Piano", 60);
        MusicComposition instrumental2 = new InstrumentalComposition("Canon in D", 
                                                                     "Johann Pachelbel", 
                                                                     252, "Classical", 
                                                                     "Orchestra", 72);
        MusicComposition instrumental3 = new InstrumentalComposition("The Entertainer", 
                                                                      "Scott Joplin", 
                                                                      190, "Jazz", 
                                                                      "Piano", 120);
        
        // Демонстрация toString()
        System.out.println("=== Созданные композиции ===");
        System.out.println(song1);
        System.out.println(song2);
        System.out.println(song3);
        System.out.println(instrumental1);
        System.out.println(instrumental2);
        System.out.println(instrumental3);
        System.out.println();
        
        // Создание альбома и запись на диск сборки
        MusicAlbum album = new MusicAlbum("Лучшие композиции");
        album.addComposition(song1);
        album.addComposition(song2);
        album.addComposition(song3);
        album.addComposition(instrumental1);
        album.addComposition(instrumental2);
        album.addComposition(instrumental3);
        
        System.out.println("=== Альбом до перестановки ===");
        System.out.println(album);
        
        // Подсчет общей продолжительности
        System.out.println("=== Статистика альбома ===");
        System.out.println("Общая продолжительность: " + album.getFormattedTotalDuration());
        System.out.println("Общая продолжительность в секундах: " + album.getTotalDuration());
        System.out.println();
        
        // Перестановка композиций на основе принадлежности к стилю
        System.out.println("=== Перестановка композиций по стилям ===");
        album.sortByStyle();
        System.out.println(album);
        
        // Поиск композиций в заданном диапазоне длины треков
        System.out.println("=== Поиск композиций по длительности ===");
        int minDuration = 180; // 3 минуты
        int maxDuration = 300; // 5 минут
        List<MusicComposition> foundCompositions = album.findCompositionsByDurationRange(minDuration, maxDuration);
        
        System.out.println("Композиции длительностью от " + minDuration + " до " + maxDuration + " секунд:");
        if (foundCompositions.isEmpty()) {
            System.out.println("Композиции не найдены");
        } else {
            for (MusicComposition comp : foundCompositions) {
                System.out.println("  - " + comp);
            }
        }
        System.out.println();
        
        // Демонстрация equals()
        System.out.println("=== Демонстрация метода equals() ===");
        MusicComposition song1Copy = new Song("Bohemian Rhapsody", "Queen", 355, "Rock", 
                                              "Freddie Mercury", true);
        MusicComposition song1Different = new Song("Bohemian Rhapsody", "Queen", 355, "Rock", 
                                                   "Freddie Mercury", false);
        
        System.out.println("song1.equals(song1Copy): " + song1.equals(song1Copy));
        System.out.println("song1.equals(song1Different): " + song1.equals(song1Different));
        System.out.println();
        
        // Демонстрация работы с геттерами и сеттерами
        System.out.println("=== Демонстрация геттеров и сеттеров ===");
        Song testSong = new Song("Test", "Artist", 200, "Pop", "Author", true);
        System.out.println("До изменения:");
        System.out.println("  Название: " + testSong.getTitle());
        System.out.println("  Исполнитель: " + testSong.getArtist());
        System.out.println("  Длительность: " + testSong.getDuration());
        System.out.println("  Стиль: " + testSong.getStyle());
        System.out.println("  Автор текста: " + testSong.getLyricsAuthor());
        System.out.println("  Есть припев: " + testSong.isHasChorus());
        
        testSong.setTitle("New Title");
        testSong.setArtist("New Artist");
        testSong.setDuration(250);
        testSong.setStyle("Rock");
        testSong.setLyricsAuthor("New Author");
        testSong.setHasChorus(false);
        
        System.out.println("\nПосле изменения:");
        System.out.println("  Название: " + testSong.getTitle());
        System.out.println("  Исполнитель: " + testSong.getArtist());
        System.out.println("  Длительность: " + testSong.getDuration());
        System.out.println("  Стиль: " + testSong.getStyle());
        System.out.println("  Автор текста: " + testSong.getLyricsAuthor());
        System.out.println("  Есть припев: " + testSong.isHasChorus());
        System.out.println();
        
        // Демонстрация получения композиций по стилю
        System.out.println("=== Композиции стиля 'Rock' ===");
        List<MusicComposition> rockCompositions = album.getCompositionsByStyle("Rock");
        for (MusicComposition comp : rockCompositions) {
            System.out.println("  - " + comp);
        }
    }
}

