package org.example.project_h2db.repository;

import org.example.project_h2db.entity.Department;
import org.springframework.data.repository.CrudRepository;

public interface DepartmentRepository extends CrudRepository<Department,Long> {}
