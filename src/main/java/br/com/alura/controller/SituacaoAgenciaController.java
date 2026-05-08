package br.com.alura.controller;

import br.com.alura.enums.SituacaoCadastral;
import br.com.alura.service.SituacaoAgenciaService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.jboss.resteasy.reactive.RestResponse;

@Path("/situacao-agencia")
public class SituacaoAgenciaController {

    private final SituacaoAgenciaService situacaoAgenciaService;

    public SituacaoAgenciaController(SituacaoAgenciaService situacaoAgenciaService) {
        this.situacaoAgenciaService = situacaoAgenciaService;
    }

    @GET
    @Path("/cnpj/{cnpj}")
    public RestResponse<SituacaoCadastral> getSituacaoAgenciaPorCnpj(@PathParam("cnpj") String cnpj) {
        return RestResponse.ok(situacaoAgenciaService.getSituacaoAgenciaPorCnpj(cnpj));
    }

    @GET
    @Path("/id/{id}")
    public RestResponse<SituacaoCadastral> getSituacaoAgenciaPorId(@PathParam("id") Long id) {
        return RestResponse.ok(situacaoAgenciaService.getSituacaoAgenciaPorId(id));
    }

    @PUT
    @Path("/cnpj/{cnpj}/{novaSituacao}")
    public RestResponse<Void> atualizarSituacaoAgenciaPorCnpj(
            @PathParam("cnpj") String cnpj,
            @PathParam("novaSituacao") SituacaoCadastral novaSituacao
    ) {
        situacaoAgenciaService.atualizarSituacaoAgencia(cnpj, novaSituacao);
        return RestResponse.noContent();
    }

    @PUT
    @Path("/id/{id}/{novaSituacao}")
    public RestResponse<Void> atualizarSituacaoAgenciaPorId(
            @PathParam("id") Long id,
            @PathParam("novaSituacao") SituacaoCadastral novaSituacao
    ) {
        situacaoAgenciaService.atualizarSituacaoAgencia(id, novaSituacao);
        return RestResponse.noContent();
    }
}
