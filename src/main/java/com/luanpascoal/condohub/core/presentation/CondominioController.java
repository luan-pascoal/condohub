package com.luanpascoal.condohub.core.presentation;

import com.luanpascoal.condohub.core.domain.Condominio;
import com.luanpascoal.condohub.core.application.CriarCondominioUseCase;
import com.luanpascoal.condohub.core.application.ListarCondominiosUseCase;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/condominios")
public class CondominioController {

    private final CriarCondominioUseCase criarCondominioUseCase;
    private final ListarCondominiosUseCase listarCondominiosUseCase;

    public CondominioController(CriarCondominioUseCase criarCondominioUseCase, ListarCondominiosUseCase listarCondominiosUseCase) {
        this.criarCondominioUseCase = criarCondominioUseCase;
        this.listarCondominiosUseCase = listarCondominiosUseCase;
    }

    // Rota para SALVAR no banco
    @PostMapping
    public CondominioResponse criarNovoCondominio(@Valid @RequestBody CondominioRequest request) {
        // 1. O Maestro salva a entidade no banco
        Condominio salvo = criarCondominioUseCase.executar(request.nome(), request.cnpj());

        // 2. Nós traduzimos para a Vitrine antes de devolver pra internet!
        return CondominioResponse.de(salvo);
    }

    // Rota para LER do banco
    @GetMapping
    public List<CondominioResponse> listarTodos() {
        // 1. Pega todas as entidades do banco
        List<Condominio> listaDoBanco = listarCondominiosUseCase.executar();

        // 2. Transforma cada entidade da lista em uma Vitrine (Usando o poder do Java Stream)
        return listaDoBanco.stream()
                .map(CondominioResponse::de)
                .toList();
    }
}