package com.github.gilmarmourajr.ms.produto.controller;

import com.github.gilmarmourajr.ms.produto.dto.ProdutoInputDTO;
import com.github.gilmarmourajr.ms.produto.dto.ProdutoResponseDTO;
import com.github.gilmarmourajr.ms.produto.entities.Produto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/produtos")
public class ProdutoController {

    @GetMapping
    public ResponseEntity<List<ProdutoResponseDTO>> getProduto() {
        List<ProdutoResponseDTO> dto = ProdutoResponseDTO.createMock();

        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<ProdutoResponseDTO> createProduto(@RequestBody ProdutoInputDTO inputDTO){
    ProdutoResponseDTO dto = new ProdutoResponseDTO(1L,
            inputDTO.getNome(), inputDTO.getDescricao(), inputDTO.getValor());


        return ResponseEntity.created(null).body(dto);
    }
}
