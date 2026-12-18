package com.demo.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;

import com.demo.model.Student;
import com.demo.util.HBUtils;

public class StudentDao {

	private Session session = HBUtils.sf.openSession();
	private Transaction tx = session.beginTransaction();

	private void closeConnection(Transaction tx, Session session) {
		tx.commit();
		session.close();
	}

	public int insertStudent(Student s) {
		int check = (int) session.save(s);
		closeConnection(tx, session);
		return check;
	}

	public int deleteStudentById(int id) {
		int check = session.createQuery("delete from Student where id=:a").setParameter("a", id).executeUpdate();
		closeConnection(tx, session);
		return check;
	}

	public List<Student> findAllStudent() {
		List<Student> lstStudent = session.createCriteria(Student.class).addOrder(Order.desc("id")).list();
		closeConnection(tx, session);
		return lstStudent;
	}

	public Student findStudentById(int id) {
		Student s = session.get(Student.class, id);
		closeConnection(tx, session);
		return s;
	}

	public int updateStudent(Student s) {
		int check = session
				.createQuery("UPDATE Student SET name = :name, city = :city, percentage = :percentage WHERE id = :id")
				.setParameter("id", s.getId()).setParameter("name", s.getName()).setParameter("city", s.getCity())
				.setParameter("percentage", s.getPercentage()).executeUpdate();
		closeConnection(tx, session);
		return check;

	}
}
