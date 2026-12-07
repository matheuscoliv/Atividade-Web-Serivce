package br.edu.pucgo.webservice;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import br.edu.pucgo.webservice.databinding.TelaRemoverBinding;
import br.edu.pucgo.webservice.viewmodel.ContatoViewModel;

public class TelaRemover extends AppCompatActivity {

    private TelaRemoverBinding binding;
    private ContatoViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = TelaRemoverBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(ContatoViewModel.class);

        viewModel.getMensagemSucesso().observe(this, msg -> {
            if (msg != null && !msg.isEmpty()) {
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
                binding.edtId.setText("");
            }
        });
        viewModel.getMensagemErro().observe(this, msg -> {
            if (msg != null && !msg.isEmpty()) {
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
            }
        });

        binding.btnRemover.setOnClickListener(v -> {
            String id = binding.edtId.getText().toString();
            new AlertDialog.Builder(this)
                    .setTitle("Remover contato")
                    .setMessage("Deseja realmente remover o contato de ID " + id + "?")
                    .setPositiveButton("Remover", (d, w) -> viewModel.remover(id))
                    .setNegativeButton("Cancelar", null)
                    .show();
        });

        Navegacao.configurar(this, binding.barra);
    }
}