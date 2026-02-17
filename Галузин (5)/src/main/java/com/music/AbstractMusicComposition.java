package com.music;

/**
 * Абстрактный класс для музыкальных композиций
 * Реализует базовую функциональность и инкапсулирует общие свойства
 */
public abstract class AbstractMusicComposition implements MusicComposition {
    private String title;
    private String artist;
    private int duration; // в секундах
    private String style;
    
    /**
     * Конструктор абстрактного класса
     */
    public AbstractMusicComposition(String title, String artist, int duration, String style) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
        this.style = style;
    }
    
    // Геттеры
    @Override
    public String getTitle() {
        return title;
    }
    
    @Override
    public String getArtist() {
        return artist;
    }
    
    @Override
    public int getDuration() {
        return duration;
    }
    
    @Override
    public String getStyle() {
        return style;
    }
    
    // Сеттеры
    public void setTitle(String title) {
        this.title = title;
    }
    
    public void setArtist(String artist) {
        this.artist = artist;
    }
    
    public void setDuration(int duration) {
        this.duration = duration;
    }
    
    public void setStyle(String style) {
        this.style = style;
    }
    
    /**
     * Преобразование длительности в формат ММ:СС
     */
    public String getFormattedDuration() {
        int minutes = duration / 60;
        int seconds = duration % 60;
        return String.format("%d:%02d", minutes, seconds);
    }
    
    @Override
    public String toString() {
        return String.format("%s - %s [%s] (%s)", artist, title, getFormattedDuration(), style);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        AbstractMusicComposition that = (AbstractMusicComposition) obj;
        return duration == that.duration &&
               title != null && title.equals(that.title) &&
               artist != null && artist.equals(that.artist) &&
               style != null && style.equals(that.style);
    }
    
    @Override
    public int hashCode() {
        int result = title != null ? title.hashCode() : 0;
        result = 31 * result + (artist != null ? artist.hashCode() : 0);
        result = 31 * result + duration;
        result = 31 * result + (style != null ? style.hashCode() : 0);
        return result;
    }
}

