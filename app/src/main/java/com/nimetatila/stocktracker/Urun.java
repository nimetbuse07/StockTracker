package com.nimetatila.stocktracker;

public class Urun {
    private String id;
    private String urunAdi;
    private int stok;

    public Urun() {} // Firestore için boş constructor

    public Urun(String id, String urunAdi, int stok) {
        this.id = id;
        this.urunAdi = urunAdi;
        this.stok = stok;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getUrunAdi() { return urunAdi; }
    public int getStok() { return stok; }
}
