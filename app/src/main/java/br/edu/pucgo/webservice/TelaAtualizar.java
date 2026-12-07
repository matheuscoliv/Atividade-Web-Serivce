package br.edu.pucgo.webservice;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import br.edu.pucgo.webservice.databinding.TelaAtualizarBinding;
import br.edu.pucgo.webservice.viewmodel.ContatoViewModel;

public class TelaAtualizar extends AppCompatActivity {

    private TelaAtualizarBinding binding;
    private ContatoViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = TelaAtualizarBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(ContatoViewModel.class);

        // "Carregar dados" preenche os campos com o contato encontrado
        viewModel.getContatoEncontrado().observe(this, contato -> {
            if (contato != null) {
                binding.edtNome.setText(contato.getNome());
                binding.edtTelefone.setText(contato.getTelefone());
            }
        });
        viewModel.getMensagemSucesso().observe(this, msg -> {
            if (msg != null && !msg.isEmpty()) {
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
            }
        });
        viewModel.getMensagemErro().observe(this, msg -> {
            if (msg != null && !msg.isEmpty()) {
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
            }
        });

        binding.btnCarregar.setOnClickListener(v ->
                viewModel.buscarPorId(binding.edtId.getText().toString()));

        binding.btnAtualizar.setOnClickListener(v -> viewModel.atualizar(
                binding.edtId.getText().toString(),
                binding.edtNome.getText().toString(),
                binding.edtTelefone.getText().toString()));

        Navegacao.configurar(this, binding.barra);
    }
}