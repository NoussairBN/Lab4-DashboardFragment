package com.example.fragmentslab;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ScanFragment extends Fragment {

    // On dit à Android quel fichier XML utiliser pour ce Fragment
    public ScanFragment() {
        super(R.layout.fragment_scan);
    }

    // C'est l'équivalent du onCreate() mais pour un Fragment
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        TextView tvStatut = view.findViewById(R.id.tv_statut_scan);
        Button btnScan = view.findViewById(R.id.btn_lancer_scan);

        btnScan.setOnClickListener(v -> {
            tvStatut.setText("✅ Analyse terminée : 0 Menace");
            tvStatut.setTextColor(0xFF00FF00); // Passe le texte en vert fluo
        });
    }
}
