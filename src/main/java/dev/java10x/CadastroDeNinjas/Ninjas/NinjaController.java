package dev.java10x.CadastroDeNinjas.Ninjas;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ninjas")
public class NinjaController {

    private NinjaService ninjaService;

    public NinjaController(NinjaService ninjaService) {
        this.ninjaService = ninjaService;
    }

    @GetMapping("/boasvindas")
    public String boasvindas(){
        return "Essa é minha primeira mensagem";
    }

    //Adicionar Ninja
    @PostMapping("/criar")
    public String criarNovoNinja () {
        return "Ninja criado";
    }

    //Listar todos os ninjas
    @GetMapping ("/listar")
    public List<NinjaModel> listarNinjas () {
        return ninjaService.listarNinjas();
    }

    //Mostrar ninja por ID
    @GetMapping ("/listarID")
    public String mostrarPorId () {
        return "Ninjas por ID: ";
    }

    //Alterar ninja por ID
    @PutMapping ("/alterar")
    public String alterarID (){
        return "Modificações salvas";
    }

    //Deletar ninja por ID
    @DeleteMapping ("/deletarID")
    public String deletarID (){
        return "Ninja removido!";
    }

}
