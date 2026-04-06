package com.example.fragmentslab;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnScan = findViewById(R.id.btn_nav_scan);
        Button btnRessources = findViewById(R.id.btn_nav_ressources);

        // Afficher le premier fragment (Scan) automatiquement au démarrage
        if (savedInstanceState == null) {
            remplacerVue(new ScanFragment(), false);
        }

        // Actions de navigation
        btnScan.setOnClickListener(v -> remplacerVue(new ScanFragment(), true));
        btnRessources.setOnClickListener(v -> remplacerVue(new RessourcesFragment(), true));
    }

    // Méthode outil pour changer de Fragment facilement
    private void remplacerVue(Fragment nouveauFragment, boolean garderHistorique) {
        FragmentManager manager = getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();

        transaction.setReorderingAllowed(true);
        transaction.replace(R.id.fragment_container, nouveauFragment); // On change la vue

        if (garderHistorique) {
            transaction.addToBackStack(null); // Permet d'utiliser le bouton retour du téléphone
        }

        transaction.commit(); // On valide l'action
    }
}