package com.example.VadarodProject.controller;

import com.example.VadarodProject.dto.CureDto;
import com.example.VadarodProject.logging.LoggingControllerAnnotation;
import com.example.VadarodProject.service.CureService;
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
@RequestMapping("/cure")
public class CureRestController {
    private final CureService cureService;

    @LoggingControllerAnnotation
    @GetMapping("/find")
    public ResponseEntity<CureDto> getCureByParam(@RequestParam("id") Long id) {
        CureDto cureDto = cureService.findById(id);
        return new ResponseEntity<>(cureDto, HttpStatus.OK);
    }

    @LoggingControllerAnnotation
    @GetMapping("/findAll")
    public ResponseEntity<List<CureDto>> getAllCure(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String direction) {
        Sort.Direction sortDirection;
        if (Objects.equals(direction, "asc")) {
            sortDirection = Sort.Direction.ASC;
        } else sortDirection = Sort.Direction.DESC;
        List<CureDto> cureDto = cureService.findAll(page, size, sort, sortDirection);
        return new ResponseEntity<>(cureDto, HttpStatus.OK);
    }

    @LoggingControllerAnnotation
    @PostMapping("/add")
    public CureDto addCure(@RequestBody @Validated CureDto cureDto) {
        return cureService.addCure(cureDto);
    }

    @LoggingControllerAnnotation
    @PostMapping("/delete")
    public CureDto deleteCure(@RequestBody CureDto cureDto) {
        return cureService.deleteCure(cureDto);
    }
}
