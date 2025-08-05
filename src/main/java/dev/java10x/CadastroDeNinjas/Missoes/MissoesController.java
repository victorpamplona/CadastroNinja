package dev.java10x.CadastroDeNinjas.Missoes;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/missoes")
public class MissoesController {
    // POST -- Usuário manda uma requisição para criar uma missão
    @PostMapping("/criar")
    public String criarMissao (){
        return "Missao criada";
    }

    // GET -- Usuário manda uma requisição para listar as missões
    @GetMapping("/listar")
    public String listarMissoes(){
        return "Lista de missões: ";
    }

    // PUT -- Usuário manda uma requisição para alterar a missão
    @PutMapping("/alterar")
    public String alterarMissoes (){
        return "Missão alterada";
    }

    // DELETE -- Usuário manda uma requisição para deletar uma missão
    @DeleteMapping ("/deletar")
    public String deletarMissao(){
        return "Missão deletada";
    }
}
