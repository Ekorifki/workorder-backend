package com.mycompany.workorderbackend.workorder.controller;

import com.mycompany.workorderbackend.workorder.model.WorkOrder;
import com.mycompany.workorderbackend.workorder.service.WorkOrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/work-orders")
public class WorkOrderController {

    private final WorkOrderService service;

    public WorkOrderController(WorkOrderService service) {
        this.service = service;
    }

    @GetMapping
    public List<WorkOrder> getAll() {
        return service.getAll();
    }

    @PostMapping
    public ResponseEntity<WorkOrder> create(@RequestBody WorkOrder wo) {
        return ResponseEntity.ok(service.create(wo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkOrder> update(@PathVariable String id, @RequestBody WorkOrder wo) {
        return ResponseEntity.ok(service.update(id, wo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
