package br.com.alura.service;

import br.com.alura.domain.Agencia;
import br.com.alura.enums.SituacaoCadastral;
import br.com.alura.exceptions.AgenciaNaoEncontradaException;
import br.com.alura.repository.SituacaoAgenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class SituacaoAgenciaService {

    private final SituacaoAgenciaRepository situacaoAgenciaRepository;

    public SituacaoAgenciaService(SituacaoAgenciaRepository situacaoAgenciaRepository) {
        this.situacaoAgenciaRepository = situacaoAgenciaRepository;
    }

    public SituacaoCadastral getSituacaoAgenciaPorCnpj(String cnpj) {
        String formattedCnpj = cnpj.replaceAll(
                "(\\d{2})(\\d{3})(\\d{3})(\\d{4})(\\d{2})",
                "$1.$2.$3/$4-$5"
        );

        Agencia agencia = situacaoAgenciaRepository.getSituacaoAgenciaPorCnpj(formattedCnpj);
        if (agencia == null) {
            throw new AgenciaNaoEncontradaException();
        }
        return agencia.getSituacaoCadastral();
    }

    public SituacaoCadastral getSituacaoAgenciaPorId(Long id) {
        Agencia agencia = situacaoAgenciaRepository.getSituacaoAgenciaPorId(id);
        if (agencia == null) {
            throw new AgenciaNaoEncontradaException();
        }
        return agencia.getSituacaoCadastral();
    }

    public void atualizarSituacaoAgencia(Object param, SituacaoCadastral novaSituacao) {

        switch (param) {
            case Long id -> situacaoAgenciaRepository.update(
                    "situacaoCadastral = ?1 where id = ?2",
                    novaSituacao,
                    id
            );

            case String cnpj -> {
                String formattedCnpj = cnpj.replaceAll(
                        "(\\d{2})(\\d{3})(\\d{3})(\\d{4})(\\d{2})",
                        "$1.$2.$3/$4-$5"
                );
                situacaoAgenciaRepository.update(
                        "situacaoCadastral = ?1 where cnpj = ?2",
                        novaSituacao,
                        formattedCnpj
                );
            }

            default -> throw new AgenciaNaoEncontradaException();
        }
    }
}
