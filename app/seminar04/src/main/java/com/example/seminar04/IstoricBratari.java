package com.example.seminar04;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class IstoricBratari extends AppCompatActivity {

    private ListView listView;
    private ArrayList<Bratara> listaBratari;
    private ArrayList<Bratara> listaDinIntent;
    private BratariAdapter adapter;
    private BratariDao dao;
    private TextView tvNumarBD;
    private int idModificat = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_istoric_bratari);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dao = BratariDatabase.getInstance(this).bratariDao();
        listView = findViewById(R.id.listView);
        tvNumarBD = findViewById(R.id.tvNumarBD);
        EditText etCautaMarca = findViewById(R.id.etCautaMarca);

        listaDinIntent = getIntent().getParcelableArrayListExtra("LISTA_BRATARI");
        if (listaDinIntent == null) {
            listaDinIntent = new ArrayList<>();
        }

        listaBratari = new ArrayList<>();
        adapter = new BratariAdapter(listaBratari, this, R.layout.item_layout);
        listView.setAdapter(adapter);

        // la deschidere: obiectele din memorie + cele salvate in bd, in acelasi ListView
        incarcaToate();

        // selectie dupa criteriu: marca
        Button btnCautaMarca = findViewById(R.id.btnCautaMarca);
        btnCautaMarca.setOnClickListener(v -> {
            String marca = etCautaMarca.getText().toString().trim();
            List<Bratara> rezultat = dao.getByMarca(marca);
            afiseaza(rezultat);
            Toast.makeText(this, rezultat.size() + " rezultate pentru \"" + marca + "\"", Toast.LENGTH_SHORT).show();
        });

        // selectie dupa criteriu: rating minim
        Button btnRatingMare = findViewById(R.id.btnRatingMare);
        btnRatingMare.setOnClickListener(v -> afiseaza(dao.getByRatingMinim(3f)));

        Button btnToate = findViewById(R.id.btnToate);
        btnToate.setOnClickListener(v -> incarcaToate());

        // stergerea tuturor inregistrarilor din bd
        Button btnStergeTot = findViewById(R.id.btnStergeTot);
        btnStergeTot.setOnClickListener(v -> {
            dao.deleteAll();
            incarcaToate();
            Toast.makeText(this, "Toate bratarile au fost sterse din BD", Toast.LENGTH_SHORT).show();
        });

        // bonus: click pe element -> deschidem formularul pentru modificare
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intentModifica = new Intent(getApplicationContext(), ActivitatePreluare.class);
            intentModifica.putExtra("MODIFICA_BRATARA", listaBratari.get(position));
            idModificat = position;
            startActivityForResult(intentModifica, 1);
        });

        // click lung: stergere din lista si din bd
        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            Bratara bratara = listaBratari.remove(position);
            if (bratara.getId() != 0) {
                dao.delete(bratara);
            }
            adapter.notifyDataSetChanged();
            actualizeazaNumar();
            Toast.makeText(this, "Bratara stearsa", Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    // aduce toate inregistrarile din bd + obiectele din memorie care nu sunt in bd (id 0)
    private void incarcaToate() {
        List<Bratara> toate = new ArrayList<>(dao.getAll());
        for (Bratara b : listaDinIntent) {
            if (b.getId() == 0) {
                toate.add(b);
            }
        }
        afiseaza(toate);
    }

    private void afiseaza(List<Bratara> bratari) {
        listaBratari.clear();
        listaBratari.addAll(bratari);
        adapter.notifyDataSetChanged();
        actualizeazaNumar();
    }

    private void actualizeazaNumar() {
        tvNumarBD.setText("Inregistrari in BD: " + dao.count());
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            Bratara brataraModificata = data.getParcelableExtra("BRATARA_MODIFICATA");
            if (brataraModificata != null) {
                if (brataraModificata.getId() != 0) {
                    // bonus: modificarea obiectului in baza de date
                    dao.update(brataraModificata);
                    // recitim din bd ca sa confirmam salvarea
                    Bratara dinBD = dao.getById(brataraModificata.getId());
                    if (dinBD != null) {
                        brataraModificata = dinBD;
                    }
                    Toast.makeText(this, "Bratara modificata in BD", Toast.LENGTH_SHORT).show();
                }
                listaBratari.set(idModificat, brataraModificata);
                adapter.notifyDataSetChanged();
            }
        }
    }
}
