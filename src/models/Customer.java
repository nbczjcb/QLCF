package models;

import java.util.Vector;

public class Customer extends Users {
	private String address;
	private String phoneNumner;
	private String email;

	public Customer() {
		super();
		this.address = " ";
		this.phoneNumner = " ";
		this.email = " ";
	}

	public Customer(int id, String name, String birth, String gender, int role_id, String username, String password,
			String address, String phoneNumner, String email) {
		super(id, name, birth, gender, role_id, username, password);
		this.address = address;
		this.phoneNumner = phoneNumner;
		this.email = email;
	}

	public Vector convertVector() {
		Vector v = new Vector();
		v.add(this.address);
		v.add(this.phoneNumner);
		v.add(this.email);

		return v;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhoneNumner() {
		return phoneNumner;
	}

	public void setPhoneNumner(String phoneNumner) {
		this.phoneNumner = phoneNumner;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "Customer [address=" + address + "\n phoneNumner=" + phoneNumner + "\n email=" + email
				+ "\n convertVector()=" + convertVector() + "\n getAddress()=" + getAddress() + "\n getPhoneNumner()="
				+ getPhoneNumner() + "\n getEmail()=" + getEmail() + "\n getUserId()=" + getUserId() + "\n getName()="
				+ getName() + "\n getAge()=" + getBirth() + "\n getGender()=" + getGender() + "\n getRole_id()="
				+ getRole_id() + "\n getUsername()=" + getUsername() + "\n getPassword()=" + getPassword()
				+ "\n toString()=" + "\n getClass()=" + getClass() + "\n hashCode()=" + hashCode() + "]";
	}

}
