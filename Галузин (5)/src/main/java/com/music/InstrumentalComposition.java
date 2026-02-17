package com.music;

/**
 * Класс для представления инструментальной композиции
 * Наследуется от AbstractMusicComposition
 */
public class InstrumentalComposition extends AbstractMusicComposition {
    private String mainInstrument; // основной инструмент
    private int tempo; // темп в BPM (удары в минуту)
    
    /**
     * Конструктор класса InstrumentalComposition
     */
    public InstrumentalComposition(String title, String artist, int duration, String style,
                                   String mainInstrument, int tempo) {
        super(title, artist, duration, style);
        this.mainInstrument = mainInstrument;
        this.tempo = tempo;
    }
    
    // Геттеры
    public String getMainInstrument() {
        return mainInstrument;
    }
    
    public int getTempo() {
        return tempo;
    }
    
    // Сеттеры
    public void setMainInstrument(String mainInstrument) {
        this.mainInstrument = mainInstrument;
    }
    
    public void setTempo(int tempo) {
        this.tempo = tempo;
    }
    
    @Override
    public String toString() {
        return super.toString() + String.format(" [Инструмент: %s, Темп: %d BPM]", 
            mainInstrument, tempo);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        if (getClass() != obj.getClass()) return false;
        
        InstrumentalComposition inst = (InstrumentalComposition) obj;
        return tempo == inst.tempo &&
               mainInstrument != null && mainInstrument.equals(inst.mainInstrument);
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + (mainInstrument != null ? mainInstrument.hashCode() : 0);
        result = 31 * result + tempo;
        return result;
    }
}

