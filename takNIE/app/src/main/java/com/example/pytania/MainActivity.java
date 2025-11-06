package com.example.pytania;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ArrayList<zadanie> zadanies = new ArrayList<>();
    private Button buttonTak;
    private Button buttonNie;
    private Button buttonNastepne;

    private int licznikPytan;


    private TextView TextViewPytanie;
    private ImageView imageViewPytanie;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        zadanies.add(new zadanie(R.drawable.kot, "czy jest fajnie", false, "tak to sa one"));
        zadanies.add(new zadanie(R.drawable.kot, "czy jest fajnie", false, "tak to sa one"));
        zadanies.add(new zadanie(R.drawable.kot, "czy jest slodkie", false, "tak to sa one"));
        buttonNie = findViewById(R.id.buttonNie);
        buttonTak = findViewById(R.id.buttonTak);
        TextViewPytanie = findViewById(R.id.TextViewPytanie);
        imageViewPytanie = findViewById(R.id.imageViewPytanie);
        buttonNastepne=findViewById(R.id.buttonNastepne);
        wyswietlPytanie(0);
        buttonNastepne.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                licznikPytan++;
                if (licznikPytan<zadanies.size()) {
                    wyswietlPytanie(licznikPytan);
                }
            }
        });
        buttonTak.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sprawdzOdpowiedz(licznikPytan,true);
            }
        });
        buttonNie.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sprawdzOdpowiedz(licznikPytan,false);
            }
        });
    }

    private void wyswietlPytanie(int ktorePytanie) {

        TextViewPytanie.setText(zadanies.get(ktorePytanie).getTrescPytania());
        imageViewPytanie.setImageResource(zadanies.get(ktorePytanie).getIdobrazek());

    }
    private void sprawdzOdpowiedz(int ktorePytanie,boolean udzielonaOdpowiedz){
        if(zadanies.get(ktorePytanie).isOdpowiedzPoprawna()==udzielonaOdpowiedz){
            zadanies.get(ktorePytanie).setCzyPoprawna(true);
            Toast.makeText(this,"udzielono poprawna odpowiedz",Toast.LENGTH_SHORT).show();

        }
        else {
            zadanies.get(ktorePytanie).setCzyPoprawna(false);
            Toast.makeText(this,"nie udzielono",Toast.LENGTH_SHORT).show();
        }
    }



}