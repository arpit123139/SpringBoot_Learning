package com.coddingshuttle.arpit.SpringBoot.services;

import com.coddingshuttle.arpit.SpringBoot.dto.EmployeeDTO;
import com.coddingshuttle.arpit.SpringBoot.entities.EmployeeEntity;
import com.coddingshuttle.arpit.SpringBoot.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ModelMapper mapper;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper mapper) {
        this.employeeRepository = employeeRepository;
        this.mapper = mapper;
    }

    public EmployeeDTO getEmployeeById(Long id) {

       EmployeeEntity employeeEntity= employeeRepository.findById(id).orElse(null);
       if(employeeEntity==null)
            return null;
        return mapper.map(employeeEntity, EmployeeDTO.class);
    }

    public List<EmployeeDTO> getAll() {
        List<EmployeeEntity> ls= employeeRepository.findAll();
        return ls.stream().map(employeeEntity -> {return mapper.map(employeeEntity,EmployeeDTO.class);}).collect(Collectors.toList());
    }

    public EmployeeDTO createEmployee(EmployeeDTO inputEmployee) {
        EmployeeEntity tosaveEntity=mapper.map(inputEmployee,EmployeeEntity.class);
        EmployeeEntity employeeEntity= employeeRepository.save(tosaveEntity);
        return mapper.map(employeeEntity, EmployeeDTO.class);
    }

    public EmployeeDTO updateEmployeeById(Long id, EmployeeDTO employeeDTO) {

        EmployeeEntity employeeEntity=mapper.map(employeeDTO,EmployeeEntity.class);
        employeeEntity.setId(id);
        return mapper.map(employeeRepository.save(employeeEntity), EmployeeDTO.class);

    }

    public boolean deleteEmployeeById(Long id) {
        boolean exsist=employeeRepository.existsById(id);
        if(!exsist)
            return false;
        employeeRepository.deleteById(id);

        return true;
    }

    public EmployeeDTO updatePartialEmployeeById(Map<String, Object> update, Long id) {
        EmployeeEntity employeeEntity=employeeRepository.findById(id).orElse(null);
        if(employeeEntity==null) return  null;

        update.forEach((key,value)->{

            Field fieldToBeUpdated= ReflectionUtils.findField(EmployeeEntity.class,key);
            fieldToBeUpdated.setAccessible(true);
            ReflectionUtils.setField(fieldToBeUpdated,employeeEntity,value);

        });

        return mapper.map(employeeRepository.save(employeeEntity),EmployeeDTO.class);

    }
}
