package edu.uph.m23si2.pertamaapp.model;

import io.realm.RealmList;
import io.realm.RealmObject;
import io.realm.annotations.PrimaryKey;

public class KRS extends RealmObject {
    @PrimaryKey
    private int krsID;
    private String semester, tahunAkademik;
    private int totalSKS;
    private RealmList<KRSdetail> detailList;
    private Mahasiswa mahasiswa;
    private Matakuliah matakuliah;

    public KRS(){}

    public KRS(int krsID, String semester, String tahunAkademik, int totalSKS, RealmList<KRSdetail> detailList, Mahasiswa mahasiswa, Matakuliah matakuliah) {
        this.krsID = krsID;
        this.semester = semester;
        this.tahunAkademik = tahunAkademik;
        this.totalSKS = totalSKS;
        this.detailList = detailList;
        this.mahasiswa = mahasiswa;
        this.matakuliah = matakuliah;
    }

    public int getKrsID() {
        return krsID;
    }

    public void setKrsID(int krsID) {
        this.krsID = krsID;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public String getTahunAkademik() {
        return tahunAkademik;
    }

    public void setTahunAkademik(String tahunAkademik) {
        this.tahunAkademik = tahunAkademik;
    }

    public int getTotalSKS() {
        return totalSKS;
    }

    public void setTotalSKS(int totalSKS) {
        this.totalSKS = totalSKS;
    }

    public RealmList<KRSdetail> getDetailList() {
        return detailList;
    }

    public void setDetailList(RealmList<KRSdetail> detailList) {
        this.detailList = detailList;
    }

    public Mahasiswa getMahasiswa() {
        return mahasiswa;
    }

    public void setMahasiswa(Mahasiswa mahasiswa) {
        this.mahasiswa = mahasiswa;
    }

    public Matakuliah getMatakuliah() {
        return matakuliah;
    }

    public void setMatakuliah(Matakuliah matakuliah) {
        this.matakuliah = matakuliah;
    }
}
