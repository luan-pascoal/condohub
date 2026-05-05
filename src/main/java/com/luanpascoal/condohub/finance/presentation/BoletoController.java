package com.luanpascoal.condohub.finance.presentation;

import com.luanpascoal.condohub.finance.application.GerarBoletoUseCase;
import com.luanpascoal.condohub.finance.application.PagarBoletoUseCase;
import com.luanpascoal.condohub.finance.domain.Boleto;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/boletos")
public class BoletoController {

    private final GerarBoletoUseCase gerarBoletoUseCase;
    private final PagarBoletoUseCase pagarBoletoUseCase; // NOVO MAESTRO AQUI!

    public BoletoController(GerarBoletoUseCase gerarBoletoUseCase, PagarBoletoUseCase pagarBoletoUseCase) {
        this.gerarBoletoUseCase = gerarBoletoUseCase;
        this.pagarBoletoUseCase = pagarBoletoUseCase;
    }

    @PostMapping
    public BoletoResponse gerarCobranca(@Valid @RequestBody BoletoRequest request) {
        Boleto salvo = gerarBoletoUseCase.executar(request.unidadeId(), request.valor(), request.dataVencimento());
        return BoletoResponse.de(salvo);
    }

    // A NOVA ROTA DE PAGAMENTO (Usando o PUT e passando o ID na URL)
    @PutMapping("/{id}/pagar")
    public BoletoResponse pagarCobranca(@PathVariable UUID id) {
        Boleto pago = pagarBoletoUseCase.executar(id);
        return BoletoResponse.de(pago); // Devolvemos o boleto para a tela ver que mudou para PAGO!
    }
}