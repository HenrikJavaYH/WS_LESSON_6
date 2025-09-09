package org.henrikjavayh.ws_lektion_6_postgressql.studentpackage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {


    List<Student> findByName(String name);

    @NoRepositoryBean
    public interface JpaRepository<Student, Long> {}

}
