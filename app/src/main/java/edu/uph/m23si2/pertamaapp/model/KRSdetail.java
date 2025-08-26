package edu.uph.m23si2.pertamaapp.model;

import io.realm.RealmObject;
import io.realm.annotations.PrimaryKey;

public class KRSdetail extends RealmObject {
    @PrimaryKey
    private int krsDetailID;
    private KRS krs;
    private Matakuliah matakuliah;
    private boolean statusAmbil;
    private int nilai;

    public KRSdetail(){}

    public KRSdetail(int krsDetailID, KRS krs, Matakuliah matakuliah, boolean statusAmbil, int nilai) {
        this.krsDetailID = krsDetailID;
        this.krs = krs;
        this.matakuliah = matakuliah;
        this.statusAmbil = statusAmbil;
        this.nilai = nilai;
    }

    public int getKrsDetailID() {
        return krsDetailID;
    }

    public void setKrsDetailID(int krsDetailID) {
        this.krsDetailID = krsDetailID;
    }

    public KRS getKrs() {
        return krs;
    }

    public void setKrs(KRS krs) {
        this.krs = krs;
    }

    public Matakuliah getMatakuliah() {
        return matakuliah;
    }

    public void setMatakuliah(Matakuliah matakuliah) {
        this.matakuliah = matakuliah;
    }

    public boolean isStatusAmbil() {
        return statusAmbil;
    }

    public void setStatusAmbil(boolean statusAmbil) {
        this.statusAmbil = statusAmbil;
    }

    public int getNilai() {
        return nilai;
    }

    public void setNilai(int nilai) {
        this.nilai = nilai;
    }
}
