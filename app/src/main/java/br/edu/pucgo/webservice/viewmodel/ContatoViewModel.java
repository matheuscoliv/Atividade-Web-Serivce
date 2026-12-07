package br.edu.pucgo.webservice.viewmodel;

import java.util.List;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import br.edu.pucgo.webservice.model.Contato;
import br.edu.pucgo.webservice.repository.ContatoRepository;

public class ContatoViewModel extends ViewModel {

    private final ContatoRepository repository = new ContatoRepository();

    private final MutableLiveData<Contato> contatoEncontrado = new MutableLiveData<>();
    private final MutableLiveData<List<Contato>> contatos = new MutableLiveData<>();
    private final MutableLiveData<String> mensagemErro = new MutableLiveData<>();
    private final MutableLiveData<String> mensagemSucesso = new MutableLiveData<>();

    public LiveData<Contato> getContatoEncontrado() { return contatoEncontrado; }
    public LiveData<List<Contato>> getContatos() { return contatos; }
    public LiveData<String> getMensagemErro() { return mensagemErro; }
    public LiveData<String> getMensagemSucesso() { return mensagemSucesso; }

    private boolean idInvalido(String id) {
        if (id == null || id.trim().isEmpty()) {
            mensagemErro.setValue("Informe o ID");
            return true;
        }
        if (!id.trim().matches("\\d+")) {
            mensagemErro.setValue("O ID deve ser um número");
            return true;
        }
        return false;
    }

    public void listar() {
        repository.listar(new ContatoRepository.Resultado<List<Contato>>() {
            @Override public void sucesso(List<Contato> dado) { contatos.setValue(dado); }
            @Override public void erro(String m) { mensagemErro.setValue(m); }
        });
    }

    public void buscarPorId(String id) {
        if (idInvalido(id)) return;
        repository.buscarPorId(id.trim(), new ContatoRepository.Resultado<Contato>() {
            @Override public void sucesso(Contato c) {
                if (c == null) mensagemErro.setValue("Contato não encontrado");
                else contatoEncontrado.setValue(c);
            }
            @Override public void erro(String m) { mensagemErro.setValue(m); }
        });
    }

    public void inserir(String nome, String telefone) {
        if (nome == null || nome.trim().isEmpty()
                || telefone == null || telefone.trim().isEmpty()) {
            mensagemErro.setValue("Preencha nome e telefone");
            return;
        }
        repository.inserir(nome.trim(), telefone.trim(), new ContatoRepository.Resultado<Boolean>() {
            @Override public void sucesso(Boolean ok) { mensagemSucesso.setValue("Contato inserido!"); }
            @Override public void erro(String m) { mensagemErro.setValue(m); }
        });
    }

    public void atualizar(String id, String nome, String telefone) {
        if (idInvalido(id)) return;
        if (nome == null || nome.trim().isEmpty()
                || telefone == null || telefone.trim().isEmpty()) {
            mensagemErro.setValue("Preencha nome e telefone");
            return;
        }
        repository.atualizar(id.trim(), nome.trim(), telefone.trim(),
                new ContatoRepository.Resultado<Boolean>() {
                    @Override public void sucesso(Boolean afetou) {
                        if (afetou) mensagemSucesso.setValue("Contato atualizado!");
                        else mensagemErro.setValue("Contato não encontrado");
                    }
                    @Override public void erro(String m) { mensagemErro.setValue(m); }
                });
    }

    public void remover(String id) {
        if (idInvalido(id)) return;
        repository.remover(id.trim(), new ContatoRepository.Resultado<Boolean>() {
            @Override public void sucesso(Boolean afetou) {
                if (afetou) mensagemSucesso.setValue("Contato removido!");
                else mensagemErro.setValue("Contato não encontrado");
            }
            @Override public void erro(String m) { mensagemErro.setValue(m); }
        });
    }
}