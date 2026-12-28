package com.example.employee.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

import org.springframework.stereotype.Repository;

import com.example.employee.entities.Employee;

@Repository
public class EmployeeRepository {

	private final JdbcTemplate jdbcTemplate;

	public EmployeeRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public int add(Employee employee) {
		String sql = "insert into employee (name,dob,position,department_id) values(?,?,?,?)";
		return jdbcTemplate.update(sql, employee.getName(), employee.getDob(), employee.getPosition(),
				employee.getDepartment_id());
	}

	public List<Employee> getAllEmployee() {
		String sql = "select e.id,e.name,e.dob,e.position,e.department_id,d.name as department "
				+ "from employee e left join department d on e.department_id =d.id";
		return jdbcTemplate.query(sql, (rs, rowNum) -> {
			Employee emp = new Employee();
			emp.setId(rs.getInt("id"));
			emp.setName(rs.getString("name"));
			emp.setDob(rs.getString("dob"));
			emp.setPosition(rs.getString("position"));
			emp.setDepartment_id(rs.getInt("department_id"));
			emp.setDepartment(rs.getString("department"));
			return emp;

		});

	}

	public Employee getById(int id) {
		String sql = "select e.id,e.name,e.dob,e.position,e.department_id, d.name as department from employee e left join "
				+ " department d on e.department_id=d.id where e.id=?";
		return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
			Employee emp = new Employee();
			emp.setId(rs.getInt("id"));
			emp.setName(rs.getString("name"));
			emp.setDob(rs.getString("dob"));
			emp.setPosition(rs.getString("position"));
			emp.setDepartment_id(rs.getInt("department_id"));
			emp.setDepartment(rs.getString("department"));
			return emp;
		}, id);
	}

	public int updateEmployee(Employee employee) {
	    String sql = "update employee set name=?,dob=?,position=?,department_id=? " + "where id=?";
	    return jdbcTemplate.update(sql, employee.getName(), employee.getDob(), employee.getPosition(),
	        employee.getDepartment_id(), employee.getId());
	  }

	  public int deleteEmployee(Employee employee) {
	    
	    String sql = "DELETE FROM employee WHERE id = ?";
	    return jdbcTemplate.update(sql, employee.getId());
	  }
}
