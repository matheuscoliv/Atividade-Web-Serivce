package br.edu.pucgo.webservice;

import android.app.Activity;
import android.content.Intent;

import br.edu.pucgo.webservice.databinding.BarraNavegacaoBinding;

public class Navegacao {

    public static void configurar(Activity atual, BarraNavegacaoBinding barra) {
        barra.btnNavBuscar.setOnClickListener(v -> ir(atual, MainActivity.class));
        barra.btnNavListar.setOnClickListener(v -> ir(atual, TelaListar.class));
        barra.btnNavInserir.setOnClickListener(v -> ir(atual, TelaInserir.class));
        barra.btnNavAtualizar.setOnClickListener(v -> ir(atual, TelaAtualizar.class));
        barra.btnNavRemover.setOnClickListener(v -> ir(atual, TelaRemover.class));
    }

    private static void ir(Activity atual, Class<?> destino) {
        if (atual.getClass() == destino) return;
        atual.startActivity(new Intent(atual, destino));
        atual.finish();
    }
}