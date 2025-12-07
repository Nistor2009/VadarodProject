package com.example.VadarodProject.controller;

import com.example.VadarodProject.dto.ClientDto;
import com.example.VadarodProject.logging.LoggingControllerAnnotation;
import com.example.VadarodProject.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@RestController
@RequestMapping("/client")
public class ClientRestController {
    private final ClientService clientService;

    @LoggingControllerAnnotation
    @GetMapping("{id}")
    public ResponseEntity<ClientDto> getClientById(@PathVariable("id") Long id) {
        ClientDto clientDto = clientService.findById(id);
        return new ResponseEntity<>(clientDto, HttpStatus.OK);
    }

    @LoggingControllerAnnotation
    @GetMapping("/find")
    public ResponseEntity<ClientDto> getClientByParam(@RequestParam("id") Long id) {
        ClientDto clientDto = clientService.findById(id);
        return new ResponseEntity<>(clientDto, HttpStatus.OK);
    }

    @LoggingControllerAnnotation
    @GetMapping("/findAll")
    public ResponseEntity<List<ClientDto>> getAllClient(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String direction) {
        Sort.Direction sortDirection;
        if (Objects.equals(direction, "asc")){
            sortDirection = Sort.Direction.ASC;
        } else sortDirection = Sort.Direction.DESC;
        List<ClientDto> clientDto = clientService.findAll(page, size, sort, sortDirection);
        return new ResponseEntity<>(clientDto, HttpStatus.OK);
    }

    @LoggingControllerAnnotation
    @PostMapping("/add")
    public ClientDto addClient(@RequestBody @Validated ClientDto clientDto) {
        return clientService.addClient(clientDto);
    }

    @LoggingControllerAnnotation
    @PostMapping("/delete")
    public ClientDto deleteClient(@RequestBody ClientDto clientDto) {
        return clientService.deleteClient(clientDto);
    }

    @LoggingControllerAnnotation
    @PostMapping("/addRecipe/{id}/{recipeId}")
    public ClientDto addRecipe(@PathVariable("id") Long id, @PathVariable("recipeId") Long recipeId) {
        return clientService.addRecipe(id, recipeId);
    }
}
