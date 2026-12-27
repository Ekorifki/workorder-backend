package com.mycompany.workorderbackend.workorder.service;

import com.mycompany.workorderbackend.workorder.model.WorkOrder;
import com.mycompany.workorderbackend.workorder.repository.WorkOrderRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WorkOrderService {

    private final WorkOrderRepository repository;

    public WorkOrderService(WorkOrderRepository repository) {
        this.repository = repository;
    }

    public List<WorkOrder> getAll() {
        return repository.findAll();
    }

    public WorkOrder create(WorkOrder wo) {
        return repository.save(wo);
    }

    public WorkOrder update(String id, WorkOrder wo) {
        wo.setIdWorkOrder(id);
        return repository.save(wo);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }
}
