package com.music;

import java.util.*;

/**
 * Класс для представления музыкального альбома/сборки
 * Инкапсулирует коллекцию композиций и операции с ней
 */
public class MusicAlbum {
    private String albumName;
    private List<MusicComposition> compositions;
    
    /**
     * Конструктор класса MusicAlbum
     */
    public MusicAlbum(String albumName) {
        this.albumName = albumName;
        this.compositions = new ArrayList<>();
    }
    
    // Геттеры
    public String getAlbumName() {
        return albumName;
    }
    
    public List<MusicComposition> getCompositions() {
        return new ArrayList<>(compositions); // возвращаем копию для инкапсуляции
    }
    
    // Сеттеры
    public void setAlbumName(String albumName) {
        this.albumName = albumName;
    }
    
    /**
     * Добавить композицию в альбом
     */
    public void addComposition(MusicComposition composition) {
        if (composition != null) {
            compositions.add(composition);
        }
    }
    
    /**
     * Добавить несколько композиций в альбом
     */
    public void addCompositions(MusicComposition... compositions) {
        for (MusicComposition comp : compositions) {
            addComposition(comp);
        }
    }
    
    /**
     * Подсчитать общую продолжительность альбома в секундах
     */
    public int getTotalDuration() {
        int total = 0;
        for (MusicComposition comp : compositions) {
            total += comp.getDuration();
        }
        return total;
    }
    
    /**
     * Получить общую продолжительность в формате ММ:СС
     */
    public String getFormattedTotalDuration() {
        int total = getTotalDuration();
        int hours = total / 3600;
        int minutes = (total % 3600) / 60;
        int seconds = total % 60;
        
        if (hours > 0) {
            return String.format("%d:%02d:%02d", hours, minutes, seconds);
        } else {
            return String.format("%d:%02d", minutes, seconds);
        }
    }
    
    /**
     * Провести перестановку композиций на основе принадлежности к стилю
     * Композиции группируются по стилям
     */
    public void sortByStyle() {
        compositions.sort(Comparator.comparing(MusicComposition::getStyle)
                                    .thenComparing(MusicComposition::getTitle));
    }
    
    /**
     * Найти композиции, соответствующие заданному диапазону длины треков
     * @param minDuration минимальная длительность в секундах
     * @param maxDuration максимальная длительность в секундах
     * @return список композиций, попадающих в диапазон
     */
    public List<MusicComposition> findCompositionsByDurationRange(int minDuration, int maxDuration) {
        List<MusicComposition> result = new ArrayList<>();
        for (MusicComposition comp : compositions) {
            int duration = comp.getDuration();
            if (duration >= minDuration && duration <= maxDuration) {
                result.add(comp);
            }
        }
        return result;
    }
    
    /**
     * Получить количество композиций в альбоме
     */
    public int getCompositionCount() {
        return compositions.size();
    }
    
    /**
     * Получить композиции определенного стиля
     */
    public List<MusicComposition> getCompositionsByStyle(String style) {
        List<MusicComposition> result = new ArrayList<>();
        for (MusicComposition comp : compositions) {
            if (comp.getStyle().equalsIgnoreCase(style)) {
                result.add(comp);
            }
        }
        return result;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Альбом: ").append(albumName).append("\n");
        sb.append("Количество композиций: ").append(getCompositionCount()).append("\n");
        sb.append("Общая продолжительность: ").append(getFormattedTotalDuration()).append("\n");
        sb.append("Композиции:\n");
        for (int i = 0; i < compositions.size(); i++) {
            sb.append(String.format("%d. %s\n", i + 1, compositions.get(i)));
        }
        return sb.toString();
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        MusicAlbum album = (MusicAlbum) obj;
        return albumName != null && albumName.equals(album.albumName) &&
               compositions != null && compositions.equals(album.compositions);
    }
    
    @Override
    public int hashCode() {
        int result = albumName != null ? albumName.hashCode() : 0;
        result = 31 * result + (compositions != null ? compositions.hashCode() : 0);
        return result;
    }
}

