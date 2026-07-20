package gr.aueb.cf.starter_data.runner;

import gr.aueb.cf.starter_data.model.Teacher;
import gr.aueb.cf.starter_data.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class TeacherRunner implements CommandLineRunner {

    private final TeacherRepository teacherRepository;

//    @Autowired
//    public TeacherRunner(TeacherRepository teacherRepository) {
//        this.teacherRepository = teacherRepository;
//    }

    @Override
    public void run(String... args) throws Exception {

//        Teacher teacher1 = new Teacher();
//        teacher1.setFirstname("John");
//        teacher1.setLastname("Papadopoulos");
//        teacher1.setActive(true);
//        teacherRepository.save(teacher1);       // Upsert
//
//        Teacher teacher2 = new Teacher();
//        teacher2.setFirstname("Alice");
//        teacher2.setLastname("Ioannou");
//        teacher2.setActive(true);
//        teacherRepository.save(teacher2);       // Upsert
//
//        Teacher teacher3 = new Teacher();
//        teacher3.setFirstname("Bob");
//        teacher3.setLastname("Giannoutsos");
//        teacher3.setActive(false);
//        teacherRepository.save(teacher3);       // Upsert

//        List<Teacher> teachers = teacherRepository.findAll();
//        teachers.forEach(System.out::println);

//        teacherRepository.findByUuid(UUID.fromString("2b6c1abd-d7e6-42f3-8095-fcb21f0b4f0d"))
//                .ifPresent(System.out::println);

//        Teacher teacher = teacherRepository.findById(2L)
//                .orElseThrow(() -> new RuntimeException("Teacher not found"));
//        teacher.setActive(false);
//        teacherRepository.save(teacher);
//        teacherRepository.delete(teacher);

        List<Teacher> teachers = teacherRepository.findActiveByPrefix("Io");
        teachers.forEach(System.out::println);
    }
}
