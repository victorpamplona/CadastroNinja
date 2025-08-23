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
    public NinjaModel criarNinja (@RequestBody NinjaModel ninja) {
        return ninjaService.criarNinja(ninja);
    }

    //Listar todos os ninjas
    @GetMapping ("/listar")
    public List<NinjaModel> listarNinjas () {
        return ninjaService.listarNinjas();
    }

    //Mostrar ninja por ID
    @GetMapping ("/listar/{id}")
    public NinjaModel listarNinjaPorId (@PathVariable Long id) {
        return ninjaService.listarNinjaPorId(id);
    }

    //Alterar ninja por ID
    @PutMapping ("/alterar/{id}")
    public NinjaModel alterarID (@PathVariable Long id,@RequestBody NinjaModel ninjaAtualizado){
        return ninjaService.alterarID(id, ninjaAtualizado);
    }

    //Deletar ninja por ID
    @DeleteMapping ("/deletar/{id}")
    public void deletarID (@PathVariable Long id){
        ninjaService.deletarId(id);
    }

}
