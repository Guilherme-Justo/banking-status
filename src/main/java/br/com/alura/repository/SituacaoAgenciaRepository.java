package br.com.alura.repository;

import br.com.alura.domain.Agencia;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDateTime;

@ApplicationScoped
public class SituacaoAgenciaRepository implements PanacheRepository<Agencia> {

    public Agencia getSituacaoAgenciaPorCnpj(String cnpj) {
        return find("cnpj", cnpj).firstResult();
    }

    public Agencia getSituacaoAgenciaPorId(Long id) {
        return find("id", id).firstResult();
    }
}
