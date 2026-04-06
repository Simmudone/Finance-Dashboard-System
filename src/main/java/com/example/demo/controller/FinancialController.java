package com.example.demo.controller;

import com.example.demo.model.*;
import com.example.demo.service.FinancialService;
import com.example.demo.util.RoleValidator;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/records")
public class FinancialController {

    private final FinancialService service;

    public FinancialController(FinancialService service) {
        this.service = service;
    }

    @PostMapping
    public FinancialRecord create(
            @RequestBody FinancialRecord record,
            @RequestParam Role role) {

        RoleValidator.checkAccess(role, "CREATE");
        return service.create(record);
    }

    @GetMapping
    public List<FinancialRecord> getAll(@RequestParam Role role) {
        RoleValidator.checkAccess(role, "READ");
        return service.getAll();
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id, @RequestParam Role role) {
        RoleValidator.checkAccess(role, "DELETE");
        service.delete(id);
        return "Deleted successfully";
    }

    @GetMapping("/summary")
    public Map<String, Double> summary(@RequestParam Role role) {
        RoleValidator.checkAccess(role, "READ");
        return service.getSummary();
    }
}