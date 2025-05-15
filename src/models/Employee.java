package models;

import java.util.Vector;

public class Employee extends Users {
	private String schedule;
	private float salary;
	private String address;
	private String phone;
	private String email;

	// Constructor mặc định
	public Employee() {
		super();
		this.schedule = "";
		this.salary = 0;
		this.address = "";
		this.phone = "";
	}

	// Constructor đầy đủ
	public Employee(int id, String name, String birth, String gender, int role_id, String username, String password,
			String schedule, float salary, String address, String phone, String email) {
		super(id, name, birth, gender, role_id, username, password);
		this.schedule = schedule;
		this.salary = salary;
		this.address = address;
		this.phone = phone;
		this.email = email;
	}

	// Getters và Setters
	public String getSchedule() {
		return schedule;
	}

	public void setSchedule(String schedule) {
		this.schedule = schedule;
	}

	public float getSalary() {
		return salary;
	}

	public void setSalary(float salary) {
		this.salary = salary;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	// Phương thức chuyển đổi dữ liệu sang Vector
	public Vector<Object> convertVector() {
		Vector<Object> v = new Vector<>();
		v.add(super.getUserId());
		v.add(super.getName()); // Họ và Tên
		v.add(super.getBirth()); // Tuổi
		v.add(this.address); // Địa chỉ
		v.add(this.phone); // Số điện thoại
		v.add(super.getGender()); // Giới tính

		return v;
	}

	// Ghi đè phương thức toString
	@Override
	public String toString() {
		return "Employee {" + "ID=" + super.getUserId() + ", Name='" + super.getName() + '\'' + ", Age="
				+ super.getBirth() + ", Gender='" + super.getGender() + '\'' + ", Address='" + this.address + '\''
				+ ", Phone='" + this.phone + '\'' + ", Schedule='" + this.schedule + '\'' + ", Salary=" + this.salary
				+ ", Username='" + super.getUsername() + '\'' + '}';
	}
}
