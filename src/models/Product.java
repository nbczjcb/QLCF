package models;

import java.util.Vector;

public class Product {
//tạo biến
	private int product_id;
	private String product_name;
	private float product_price;
	private int product_type_id;
	private String product_type_name;

	public Product() {
//set giá trị mặc định
		this.product_id = 0;
		this.product_name = "";
		this.product_price = 0;
		this.product_type_id = 0;
		this.product_type_name = "";

	}

	public Product(int product_id, String product_name, float product_price, int product_type_id,
			String product_type_name) {
		this.product_id = product_id;
		this.product_name = product_name;
		this.product_price = product_price;
		this.product_type_id = product_type_id;
		this.product_type_name = product_type_name;
	}

	public int getProduct_id() {
		return product_id;
	}

	public void setProduct_id(int product_id) {
		this.product_id = product_id;
	}

	public String getProduct_name() {
		return product_name;
	}

	public void setProduct_name(String product_name) {
		this.product_name = product_name;
	}

	public float getProduct_price() {
		return product_price;
	}

	public void setProduct_price(float product_price) {
		this.product_price = product_price;
	}

	public int getProduct_type_id() {
		return product_type_id;
	}

	public void setProduct_type_id(int product_type_id) {
		this.product_type_id = product_type_id;
	}

	public String getProduct_type_name() {
		return product_type_name;
	}

	public void setProduct_type_name(String product_type_name) {
		this.product_type_name = product_type_name;
	}

	@Override
	public String toString() {
		return "Product [product_id=" + product_id + ", product_name=" + product_name + ", product_price="
				+ product_price + ", product_type_id=" + product_type_id + ", product_type_name=" + product_type_name
				+ "]";
	}

	public Vector<Object> ConvertVector() {
//chuyển thông tin về 1 vector
		Vector<Object> p = new Vector<>();
		p.add(product_id);
		p.add(product_name);
		p.add(product_price);
		p.add(product_type_id);
		p.add(product_type_name);

		return p;
	}
}
