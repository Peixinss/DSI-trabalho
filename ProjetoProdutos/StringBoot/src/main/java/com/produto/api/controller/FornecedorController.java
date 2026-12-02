package com.produto.api.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.produto.api.model.Fornecedor;
import com.produto.api.repository.FornecedorRepository;


@RestController
@RequestMapping("api/fornecedor")
public class FornecedorController {

    @Autowired
    private FornecedorRepository fornecedorRepository;

    @GetMapping
    public List<Fornecedor> listarFornecedores(){
        return fornecedorRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Fornecedor> cadastrar(@RequestBody Fornecedor fornecedor) {
        fornecedorRepository.save(fornecedor);
        return ResponseEntity.status(HttpStatus.CREATED).body(fornecedor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Fornecedor> alterar(@PathVariable Long id, @RequestBody Fornecedor fornecedorAtualizado) {
        return fornecedorRepository.findById(id)
                .map(fornecedorExistente -> {
                    fornecedorExistente.setRazaoSocial(fornecedorAtualizado.getRazaoSocial());
                    fornecedorExistente.setCnpj(fornecedorAtualizado.getCnpj());
                    fornecedorExistente.setEmail(fornecedorAtualizado.getEmail());
                    fornecedorExistente.setTelefone(fornecedorAtualizado.getTelefone());
                    fornecedorExistente.setEndereco(fornecedorAtualizado.getEndereco());

                    Fornecedor fornecedorSalvo = fornecedorRepository.save(fornecedorExistente);
                    return ResponseEntity.ok(fornecedorSalvo);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("{id}")
    public ResponseEntity<Fornecedor> buscarPorId(@PathVariable Long id){
        return fornecedorRepository.findById(id).map(ResponseEntity :: ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id){
        if(!fornecedorRepository.existsById(id)){
            return ResponseEntity.notFound().build();
        }
        fornecedorRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}