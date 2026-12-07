package br.edu.pucgo.webservice;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import br.edu.pucgo.webservice.databinding.ActivityMainBinding;
import br.edu.pucgo.webservice.viewmodel.ContatoViewModel;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private ContatoViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(ContatoViewModel.class);

        setupObservers();
        setupListeners();
    }

    private void setupObservers() {
        viewModel.getContatoEncontrado().observe(this, contato -> {
            if (contato != null) {
                binding.txtNome.setText("Nome: " + contato.getNome());
                binding.txtTelefone.setText("Telefone: " + contato.getTelefone());
            }
        });

        viewModel.getMensagemErro().observe(this, msg -> {
            if (msg != null && !msg.isEmpty()) {
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupListeners() {
        binding.btnBuscar.setOnClickListener(v ->
                viewModel.buscarPorId(binding.edtId.getText().toString()));

        Navegacao.configurar(this, binding.barra);
    }
}