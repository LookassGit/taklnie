package com.example.pytania;

public class zadanie {
    private  int idobrazek;
    private String trescPytania;
    private boolean odpowiedzPoprawna;
    private  String odpowiedz;
    private  boolean czyPoprawna;

    public zadanie(int idobrazek, boolean czyPoprawna, String odpowiedz, boolean odpowiedzPoprawna, String trescPytania) {
        this.idobrazek = idobrazek;
        this.czyPoprawna = czyPoprawna;
        this.odpowiedz = odpowiedz;
        this.odpowiedzPoprawna = odpowiedzPoprawna;
        this.trescPytania = trescPytania;
    }

    public zadanie(int zdj1, String czyJestFajnie, boolean b, String takToSaOne) {
    }

    public int getIdobrazek() {
        return idobrazek;
    }

    public String getTrescPytania() {
        return trescPytania;
    }

    public boolean isOdpowiedzPoprawna() {
        return odpowiedzPoprawna;
    }

    public String getOdpowiedz() {
        return odpowiedz;
    }

    public boolean isCzyPoprawna() {
        return czyPoprawna;
    }

    public void setCzyPoprawna(boolean czyPoprawna) {
        this.czyPoprawna = czyPoprawna;
    }
}
