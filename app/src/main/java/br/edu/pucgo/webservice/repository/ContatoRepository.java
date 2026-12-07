package br.edu.pucgo.webservice.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import br.edu.pucgo.webservice.model.Contato;
import br.edu.pucgo.webservice.service.RetrofitClient;
import br.edu.pucgo.webservice.service.SupabaseApiService;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ContatoRepository {

    private final SupabaseApiService api =
            RetrofitClient.getClient().create(SupabaseApiService.class);

    public interface Resultado<T> {
        void sucesso(T dado);
        void erro(String mensagem);
    }

    // READ: todos os contatos
    public void listar(Resultado<List<Contato>> r) {
        api.buscarContatos("*", "id.asc").enqueue(new Callback<List<Contato>>() {
            @Override
            public void onResponse(Call<List<Contato>> call, Response<List<Contato>> resp) {
                if (resp.isSuccessful()) r.sucesso(resp.body());
                else r.erro("Erro " + resp.code());
            }
            @Override
            public void onFailure(Call<List<Contato>> call, Throwable t) {
                r.erro("Sem conexão: " + t.getMessage());
            }
        });
    }

    // READ: um contato por id (entrega null se não existir)
    public void buscarPorId(String id, Resultado<Contato> r) {
        api.buscarPorId("eq." + id, "*").enqueue(new Callback<List<Contato>>() {
            @Override
            public void onResponse(Call<List<Contato>> call, Response<List<Contato>> resp) {
                if (!resp.isSuccessful()) { r.erro("Erro " + resp.code()); return; }
                List<Contato> lista = resp.body();
                r.sucesso(lista != null && !lista.isEmpty() ? lista.get(0) : null);
            }
            @Override
            public void onFailure(Call<List<Contato>> call, Throwable t) {
                r.erro("Sem conexão: " + t.getMessage());
            }
        });
    }

    // CREATE
    public void inserir(String nome, String telefone, Resultado<Boolean> r) {
        Contato novo = new Contato(null, nome, telefone);
        api.inserirContato(novo, "return=minimal").enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> resp) {
                if (resp.isSuccessful()) r.sucesso(true);
                else r.erro("Erro " + resp.code());
            }
            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                r.erro("Sem conexão: " + t.getMessage());
            }
        });
    }

    // UPDATE
    public void atualizar(String id, String nome, String telefone, Resultado<Boolean> r) {
        Map<String, String> campos = new HashMap<>();
        campos.put("nome", nome);
        campos.put("telefone", telefone);
        api.atualizarContato("eq." + id, campos, "return=representation")
                .enqueue(aoAfetarLinhas(r));
    }

    // DELETE
    public void remover(String id, Resultado<Boolean> r) {
        api.removerContato("eq." + id, "return=representation")
                .enqueue(aoAfetarLinhas(r));
    }

    // Reaproveitado por PATCH e DELETE: lista vazia = nenhuma linha afetada (id inexistente)
    private Callback<List<Contato>> aoAfetarLinhas(Resultado<Boolean> r) {
        return new Callback<List<Contato>>() {
            @Override
            public void onResponse(Call<List<Contato>> call, Response<List<Contato>> resp) {
                if (!resp.isSuccessful()) { r.erro("Erro " + resp.code()); return; }
                List<Contato> afetados = resp.body();
                r.sucesso(afetados != null && !afetados.isEmpty());
            }
            @Override
            public void onFailure(Call<List<Contato>> call, Throwable t) {
                r.erro("Sem conexão: " + t.getMessage());
            }
        };
    }
}