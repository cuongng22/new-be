package com.example.demo.repository;

import com.example.demo.table.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IStudentRepository extends JpaRepository<Student, Long> {

    // Những hàm có sẵn tự tìm hiểu nhé, chỉ cần gọi và truyền data vào jpa sẽ tự làm. ví dụ findById, deletebyId, findBy...

//    //query - nếu phức tạp cần viết tay, tự custom thêm
//    @Query("SELECT s FROM Student s WHERE s.name = :name")
//    Student findStudent(@Param("name") String name);
}
