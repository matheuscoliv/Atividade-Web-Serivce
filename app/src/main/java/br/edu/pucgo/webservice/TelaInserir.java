package br.edu.pucgo.webservice;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import br.edu.pucgo.webservice.databinding.TelaInserirBinding;
import br.edu.pucgo.webservice.viewmodel.ContatoViewModel;

public class TelaInserir extends AppCompatActivity {

    private TelaInserirBinding binding;
    private ContatoViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = TelaInserirBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(ContatoViewModel.class);

        viewModel.getMensagemSucesso().observe(this, msg -> {
            if (msg != null && !msg.isEmpty()) {
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
                binding.edtNome.setText("");
                binding.edtTelefone.setText("");
            }
        });
        viewModel.getMensagemErro().observe(this, msg -> {
            if (msg != null && !msg.isEmpty()) {
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
            }
        });

        binding.btnInserir.setOnClickListener(v -> viewModel.inserir(
                binding.edtNome.getText().toString(),
                binding.edtTelefone.getText().toString()));

        Navegacao.configurar(this, binding.barra);
    }
}