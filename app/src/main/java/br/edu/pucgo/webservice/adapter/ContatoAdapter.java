package br.edu.pucgo.webservice.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import br.edu.pucgo.webservice.databinding.ListaContatoBinding;
import br.edu.pucgo.webservice.model.Contato;

public class ContatoAdapter extends RecyclerView.Adapter<ContatoAdapter.ViewHolder> {

    private final List<Contato> listaContatos = new ArrayList<>();

    public void setContatos(List<Contato> contatos) {
        listaContatos.clear();
        if (contatos != null) listaContatos.addAll(contatos);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ListaContatoBinding binding = ListaContatoBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(listaContatos.get(position));
    }

    @Override
    public int getItemCount() {
        return listaContatos.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final ListaContatoBinding binding;

        public ViewHolder(ListaContatoBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Contato c) {
            binding.txtId.setText(c.getId() != null ? c.getId() : "");
            binding.txtNome.setText(c.getNome() != null ? c.getNome() : "");
            binding.txtTelefone.setText(c.getTelefone() != null ? c.getTelefone() : "");
        }
    }
}