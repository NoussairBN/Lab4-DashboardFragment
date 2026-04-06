package com.example.fragmentslab;

import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class RessourcesFragment extends Fragment {

    private TextView tvLimiteCpu;
    private int chargeActuelle = 0;
    private static final String CLE_SAUVEGARDE = "memoire_cpu";

    public RessourcesFragment() {
        super(R.layout.fragment_ressources);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        tvLimiteCpu = view.findViewById(R.id.tv_limite_cpu);
        SeekBar seekCpu = view.findViewById(R.id.seekbar_cpu);

        // 1. Restauration de la valeur si on a tourné le téléphone
        if (savedInstanceState != null) {
            chargeActuelle = savedInstanceState.getInt(CLE_SAUVEGARDE, 0);
            seekCpu.setProgress(chargeActuelle);
            tvLimiteCpu.setText("Charge CPU Max : " + chargeActuelle + "%");
        }

        // 2. Action quand on bouge la barre
        seekCpu.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progression, boolean fromUser) {
                chargeActuelle = progression;
                tvLimiteCpu.setText("Charge CPU Max : " + progression + "%");
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {} // Inutile ici
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {} // Inutile ici
        });
    }

    // 3. Sauvegarde de la valeur juste avant que l'écran ne tourne
    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(CLE_SAUVEGARDE, chargeActuelle); // On met la valeur dans le coffre
    }
}
