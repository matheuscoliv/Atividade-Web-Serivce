package br.edu.pucgo.webservice;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import br.edu.pucgo.webservice.adapter.ContatoAdapter;
import br.edu.pucgo.webservice.databinding.TelaListarBinding;
import br.edu.pucgo.webservice.viewmodel.ContatoViewModel;

public class TelaListar extends AppCompatActivity {

    private TelaListarBinding binding;
    private ContatoViewModel viewModel;
    private final ContatoAdapter adapter = new ContatoAdapter();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = TelaListarBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.recyclerViewContatos.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerViewContatos.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(ContatoViewModel.class);

        viewModel.getContatos().observe(this, adapter::setContatos);
        viewModel.getMensagemErro().observe(this, msg -> {
            if (msg != null && !msg.isEmpty()) {
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
            }
        });

        Navegacao.configurar(this, binding.barra);
        viewModel.listar();
    }
}