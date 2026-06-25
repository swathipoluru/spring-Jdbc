package com.coders.springjdbc.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import com.coders.springjdbc.first.Student;

@Component
public class DaoImp implements Dao {

    @Autowired
    JdbcTemplate template;

    // RowMapper implementation
//    RowMapper<Student> rm = new RowMapper<Student>() {
//        @Override
//        public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
//            Student std = new Student();
//            std.setId(rs.getInt(1));
//            std.setName(rs.getString(2));
//            std.setAge(rs.getInt(3));
//            std.setMarks(rs.getInt(4));
//            return std;
//        }
//    };
    
     RowMapper<Student> rm=new BeanPropertyRowMapper<Student>(Student.class);
    
    @Override
    public void insertData(Student std) {
        String sql = "insert into student values(?,?,?,?)";
        template.update(sql, std.getId(), std.getName(), std.getAge(), std.getMarks());  //  What happens internally:
//        Connection is created
//        PreparedStatement is created
//        Values are set to ? placeholders
//        Query is executed
//        Connection is closed
        System.out.println("Inserted successfully!");
    }

    @Override
    public void updateData(Student std) {
        String sql = "update student set name=? where id=?";
        template.update(sql, std.getName(), std.getId());
        System.out.println("Updated successfully!");
    }

    @Override
    public void deleteData(Student std) {
        String sql = "delete from student where id=?";
        template.update(sql, std.getId());
        System.out.println("Deleted successfully!");
    }

    @Override
    public void selectStudentById(Student std) {
        String sql = "select * from student where id=?";
        Student s = template.queryForObject(sql, rm, std.getId());
        System.out.println(s);
    }

	@Override
	public void selectStudentDetails() {
		String sql = "select * from student";
        List<Student> s = template.query(sql, rm);
        System.out.println(s);
		
	}
}
