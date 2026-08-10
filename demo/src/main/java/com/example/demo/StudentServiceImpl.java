package com.example.demo;


import lombok.RequiredArgsConstructor;
import com.example.demo.studentrepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements studentservice {
    private final studentrepo studentRepository;

    @Override
    public student save(student student) {
        return studentRepository.save(student);
    }

    @Override
    public List<student> getAll() {
        return studentRepository.findAll();
    }

    @Override
    public student getById(String id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    @Override
    public student update(String id, student student) {
        student existing = getById(id);
        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setAge(student.getAge());
        return studentRepository.save(existing);
    }

    @Override
    public void delete(String id) {
        studentRepository.deleteById(id);
    }
}
