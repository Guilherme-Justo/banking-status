package br.com.alura.consumers;

import br.com.alura.domain.Agencia;
import br.com.alura.repository.SituacaoAgenciaRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.quarkus.logging.Log;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.reactive.messaging.Incoming;

import java.time.LocalDateTime;

@ApplicationScoped
public class DataMudancaSituacaoConsumer {

    private final ObjectMapper objectMapper;
    private final SituacaoAgenciaRepository situacaoAgenciaRepository;

    public DataMudancaSituacaoConsumer(ObjectMapper objectMapper, SituacaoAgenciaRepository situacaoAgenciaRepository) {
        this.objectMapper = objectMapper;
        this.situacaoAgenciaRepository = situacaoAgenciaRepository;
    }

    @Transactional
    @Incoming("banking-service-channel")
    public void consumeMessage(String message) {
        try {
            Log.info(message);
            Agencia agencia = objectMapper.readValue(message, Agencia.class);
            agencia.setDataAtualizacao(LocalDateTime.now());

            String formattedCnpj = agencia.getCnpj().replaceAll(
                    "(\\d{2})(\\d{3})(\\d{3})(\\d{4})(\\d{2})",
                    "$1.$2.$3/$4-$5"
            );

            situacaoAgenciaRepository.update("dataAtualizacao = ?1 where cnpj = ?2", agencia.getDataAtualizacao(), formattedCnpj);
        } catch (JsonProcessingException ex) {
            Log.error(ex.getMessage());
            throw new RuntimeException();
        }
    }
}
