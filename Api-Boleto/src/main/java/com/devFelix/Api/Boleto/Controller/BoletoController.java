package com.devFelix.Api.Boleto.Controller;

import com.devFelix.Api.Boleto.Dto.BoletoDto;
import com.devFelix.Api.Boleto.Dto.BoletoRequest;
import com.devFelix.Api.Boleto.Service.BoletoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/boleto")
@RequiredArgsConstructor
public class BoletoController {

    private final BoletoService service;

    @PostMapping()
    public ResponseEntity<BoletoDto> save(@Valid @RequestBody BoletoRequest request){
        BoletoDto salvarBoleto = service.salvar(request.getCodigoBarras());
        return ResponseEntity.status(HttpStatus.CREATED).body(salvarBoleto);
    }

    @GetMapping("/buscar/{codigoBarras}")
    public ResponseEntity<BoletoDto> getByCodigoBarras(@PathVariable("codigoBarras") String codigoBarras){
        BoletoDto boletoDto = service.buscarPorCodigoBarras(codigoBarras);
        return ResponseEntity.ok(boletoDto);
    }

}
