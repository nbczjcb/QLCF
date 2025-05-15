package models;

public class CoffeeManager extends Users {

	private double salary;

	public CoffeeManager() {
		super();
		this.salary = 0;
		// TODO Auto-generated constructor stub
	}

	public CoffeeManager(int userId, String name, String birth, String gender, int role_id, String username,
			String password, double salary) {
		super(userId, name, birth, gender, role_id, username, password);
		this.salary = salary;
		// TODO Auto-generated constructor stub
	}

	public CoffeeManager(double salary) {
		super();
		this.salary = salary;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "CoffeeManager [salary=" + salary + ", getSalary()=" + getSalary() + ", getUserId()=" + getUserId()
				+ ", getName()=" + getName() + ", getAge()=" + getBirth() + ", getGender()=" + getGender()
				+ ", getRole_id()=" + getRole_id() + ", getUsername()=" + getUsername() + ", getPassword()="
				+ getPassword() + "]";
	}

}
