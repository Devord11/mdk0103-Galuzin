package com.music;

/**
 * Класс для представления песни (вокальной композиции)
 * Наследуется от AbstractMusicComposition
 */
public class Song extends AbstractMusicComposition {
    private String lyricsAuthor; // автор текста
    private boolean hasChorus; // наличие припева
    
    /**
     * Конструктор класса Song
     */
    public Song(String title, String artist, int duration, String style, 
                String lyricsAuthor, boolean hasChorus) {
        super(title, artist, duration, style);
        this.lyricsAuthor = lyricsAuthor;
        this.hasChorus = hasChorus;
    }
    
    // Геттеры
    public String getLyricsAuthor() {
        return lyricsAuthor;
    }
    
    public boolean isHasChorus() {
        return hasChorus;
    }
    
    // Сеттеры
    public void setLyricsAuthor(String lyricsAuthor) {
        this.lyricsAuthor = lyricsAuthor;
    }
    
    public void setHasChorus(boolean hasChorus) {
        this.hasChorus = hasChorus;
    }
    
    @Override
    public String toString() {
        return super.toString() + String.format(" [Текст: %s, Припев: %s]", 
            lyricsAuthor, hasChorus ? "да" : "нет");
    }
    
    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        if (getClass() != obj.getClass()) return false;
        
        Song song = (Song) obj;
        return hasChorus == song.hasChorus &&
               lyricsAuthor != null && lyricsAuthor.equals(song.lyricsAuthor);
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + (lyricsAuthor != null ? lyricsAuthor.hashCode() : 0);
        result = 31 * result + (hasChorus ? 1 : 0);
        return result;
    }
}

