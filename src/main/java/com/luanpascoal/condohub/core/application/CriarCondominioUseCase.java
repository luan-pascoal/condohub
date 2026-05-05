package com.luanpascoal.condohub.core.application;

import com.luanpascoal.condohub.core.domain.Condominio;
import com.luanpascoal.condohub.core.infrastructure.CondominioRepository;
import org.springframework.stereotype.Service;

@Service
public class CriarCondominioUseCase {

    private final CondominioRepository repository;

    public CriarCondominioUseCase(CondominioRepository repository) {
        this.repository = repository;
    }

    public Condominio executar(String nome, String cnpj) {

        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do condomínio é obrigatório!");
        }

        Condominio novoCondominio = new Condominio(nome, cnpj);

        // 1. Criamos os blocos
        novoCondominio.adicionarBloco("Torre A");
        novoCondominio.adicionarBloco("Torre B");

        // 2. Pegamos a Torre A (que é o bloco 0 da lista) e colocamos dois apartamentos nela
        novoCondominio.getBlocos().get(0).adicionarUnidade("101");
        novoCondominio.getBlocos().get(0).adicionarUnidade("102");

        // Salvamos no banco e guardamos o resultado numa variável
        Condominio salvo = repository.save(novoCondominio);

        // O nosso "truque" para vermos o ID sem precisar do H2 Console!
        System.out.println("\n=======================================================");
        System.out.println("🏢 ID DA UNIDADE 101 GERADO: " + salvo.getBlocos().get(0).getUnidades().get(0).getId());
        System.out.println("=======================================================\n");

        return salvo;
    }
}