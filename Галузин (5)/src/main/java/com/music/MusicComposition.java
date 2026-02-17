package com.music;

/**
 * Интерфейс для музыкальных композиций
 */
public interface MusicComposition {
    /**
     * Получить длительность композиции в секундах
     */
    int getDuration();
    
    /**
     * Получить стиль композиции
     */
    String getStyle();
    
    /**
     * Получить название композиции
     */
    String getTitle();
    
    /**
     * Получить исполнителя
     */
    String getArtist();
}

