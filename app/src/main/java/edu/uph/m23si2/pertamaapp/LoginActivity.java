package edu.uph.m23si2.pertamaapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import edu.uph.m23si2.pertamaapp.model.KRS;
import edu.uph.m23si2.pertamaapp.model.KRSdetail;
import edu.uph.m23si2.pertamaapp.model.Mahasiswa;
import edu.uph.m23si2.pertamaapp.model.Matakuliah;
import edu.uph.m23si2.pertamaapp.model.Prodi;
import io.realm.Realm;
import io.realm.RealmConfiguration;
import io.realm.RealmList;

public class LoginActivity extends AppCompatActivity {
    Button btnLogin;
    EditText edtNama, edtPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Realm.init(this);
        RealmConfiguration config = new RealmConfiguration.Builder()
                .name("default.realm")
                .schemaVersion(1)
                .allowWritesOnUiThread(true) // sementara aktifkan untuk demo
                .deleteRealmIfMigrationNeeded()
                .build();
        Realm.setDefaultConfiguration(config);

        btnLogin = findViewById(R.id.btnLogin);
        edtNama = findViewById(R.id.edtNama);
        edtPassword = findViewById(R.id.edtPassword);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toDashboard();
            }
        });
    }

    public void initData(){ // menambahkan prodi dan matakuliah
        Realm realm = Realm.getDefaultInstance();
        realm.executeTransaction(r -> {
            Number maxId = r.where(Mahasiswa.class).max("studentID");
            Prodi prodiSI = r.createObject(Prodi.class, 0);
            prodiSI.setFakultas("Fakultas Teknologi Informasi");
            prodiSI.setNama("Sistem Informasi");

//            Matakuliah matMobile = r.createObject(Matakuliah.class, 0);
//            matMobile.setNama("Pemrograman Mobile Lanjut");
//            matMobile.setSks(3);
//            matMobile.setProdi(prodiSI);
//
//            Matakuliah matPBO = r.createObject(Matakuliah.class, 1);
//            matMobile.setNama("Pemrograman Berorientasi Objek");
//            matMobile.setSks(3);
//            matMobile.setProdi(prodiSI);

            Mahasiswa mhs = r.createObject(Mahasiswa.class, 0);
            mhs.setNama("Thomas Herpin");
            mhs.setJenisKelamin("Laki-laki");
            mhs.setHobi("Makan");
            mhs.setEmail("thomas01@student.uph.edu");
            mhs.setProdi("Sistem Informasi");

            Matakuliah mk1 = r.createObject(Matakuliah.class, 0);
            mk1.setNama("Keamanan Siber");
            mk1.setSks(3);
            mk1.setProdi(prodiSI);

            Matakuliah mk2 = r.createObject(Matakuliah.class, 1);
            mk2.setNama("Manajemen Proyek Sistem Informasi");
            mk2.setSks(3);
            mk2.setProdi(prodiSI);

            Matakuliah mk3 = r.createObject(Matakuliah.class, 2);
            mk3.setNama("Analisis dan Perancangan Sistem Informasi");
            mk3.setSks(4);
            mk3.setProdi(prodiSI);

            Matakuliah mk4 = r.createObject(Matakuliah.class, 3);
            mk4.setNama("Tata Kelola TI");
            mk4.setSks(3);
            mk4.setProdi(prodiSI);

            Matakuliah mk5 = r.createObject(Matakuliah.class, 4);
            mk5.setNama("Pemrograman Berbasis Web");
            mk5.setSks(3);
            mk5.setProdi(prodiSI);

            Matakuliah mk6 = r.createObject(Matakuliah.class, 5);
            mk6.setNama("Transformasi Digital");
            mk6.setSks(3);
            mk6.setProdi(prodiSI);

            Matakuliah mk7 = r.createObject(Matakuliah.class, 5);
            mk6.setNama("Jaringan Komputer");
            mk6.setSks(3);
            mk6.setProdi(prodiSI);

            KRS krs = r.createObject(KRS.class, 0);
            krs.setSemester("4");
            krs.setTahunAkademik("2025/2026");
            krs.setTotalSKS(19);
            krs.setMahasiswa(mhs);

            RealmList<KRSdetail> detailList = new RealmList<>();
            KRSdetail d1 = r.createObject(KRSdetail.class, 0);
            d1.setKrs(krs);
            d1.setMatakuliah(mk1);
            d1.setStatusAmbil(true);

            KRSdetail d2 = r.createObject(KRSdetail.class, 1);
            d2.setKrs(krs);
            d2.setMatakuliah(mk2);
            d2.setStatusAmbil(true);

            KRSdetail d3 = r.createObject(KRSdetail.class, 2);
            d3.setKrs(krs);
            d3.setMatakuliah(mk3);
            d3.setStatusAmbil(true);

            KRSdetail d4 = r.createObject(KRSdetail.class, 3);
            d4.setKrs(krs);
            d4.setMatakuliah(mk4);
            d4.setStatusAmbil(true);

            KRSdetail d5 = r.createObject(KRSdetail.class, 4);
            d5.setKrs(krs);
            d5.setMatakuliah(mk5);
            d5.setStatusAmbil(true);

            KRSdetail d6 = r.createObject(KRSdetail.class, 5);
            d6.setKrs(krs);
            d6.setMatakuliah(mk6);
            d6.setStatusAmbil(true);

            KRSdetail d7 = r.createObject(KRSdetail.class, 5);
            d6.setKrs(krs);
            d6.setMatakuliah(mk7);
            d6.setStatusAmbil(false);

            detailList.add(d1);
            detailList.add(d2);
            detailList.add(d3);
            detailList.add(d4);
            detailList.add(d5);
            detailList.add(d6);
            detailList.add(d7);
            krs.setDetailList(detailList);

        });
        Toast.makeText(this, "Data KRS tersimpan", Toast.LENGTH_SHORT).show();
    }
    public void toProfil(){
        Intent intent = new Intent(this,ProfilActivity.class);
        intent.putExtra("nama",edtNama.getText().toString());
        startActivity(intent);
    }
    public void toDashboard(){
        Intent intent = new Intent(this,DashboardActivity.class);
        startActivity(intent);
    }
}