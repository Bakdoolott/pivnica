package com.github.bakdoolott.coreservice.controller;

import com.github.bakdoolott.coreservice.models.dto.TableOnDateDto;
import com.github.bakdoolott.coreservice.models.dto.request.CreateTableRequest;
import com.github.bakdoolott.coreservice.models.dto.request.UpdateTableRequest;
import com.github.bakdoolott.coreservice.models.dto.response.TableResponse;
import com.github.bakdoolott.coreservice.services.TableService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/core/table")
@Tag(name = "Столы")
public class TableController {
    private final TableService service;

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_OWNER')")
    @Operation(
            summary = "Создание стола",
            description = "Столы могут создавать ADMIN и OWNER"
    )
    public ResponseEntity<List<TableResponse>> create(@RequestBody @Valid List<CreateTableRequest> request){
        return new ResponseEntity<>(service.create(request), HttpStatus.CREATED);
    }

    @PatchMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_OWNER')")
    @Operation(
            summary = "Обновление стола списком",
            description = "Принимает список и обновляет всех"
    )
    public ResponseEntity<List<TableResponse>> update(@RequestBody @Valid List<UpdateTableRequest> request){
        return new ResponseEntity<>(service.update(request), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Нахождение одного стола по Id")
    public ResponseEntity<TableResponse> getById(@PathVariable Long id){
        return new ResponseEntity<>(service.getById(id), HttpStatus.OK);
    }

    @GetMapping("/get-hall-tables/{id}")
    @PreAuthorize("isAuthenticated()")
    @Operation(
            summary = "Нахождение столов одного зала",
            description = "Находит все столы по Id зала. Возвращает список"
    )
    public ResponseEntity<List<TableResponse>> getTablesByHallId(@PathVariable Long id){
        return new ResponseEntity<>(service.findTablesByHallId(id), HttpStatus.OK);
    }

    @GetMapping("/get-hall-tables/{id}/on-date")
    @PreAuthorize("isAuthenticated()")
    @Operation(
            summary = "Находит забронированные столы одного зала на определенную дату",
            description = "Возвращает все столы зала,если дата не указана используется сегодняшняя"
    )
    public ResponseEntity<List<TableOnDateDto>> getTablesByHallOnDate(
            @PathVariable Long id,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(service.findTablesByHallOnDate(id, date));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_OWNER')")
    @Operation(summary = "Удаление стола по id")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        service.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }


}
