package models;

import java.util.Vector;

public class Supplier {
	private int supplier_id;
	private String supplier_name;
	private String supplier_item_name;

	public Supplier() {
		this.supplier_id = 0;
		this.supplier_name = "";
		this.supplier_item_name = "";
	}

	public Supplier(int supplier_id, String supplier_name, String supplier_item_name) {
		this.supplier_id = supplier_id;
		this.supplier_name = supplier_name;
		this.supplier_item_name = supplier_item_name;
	}

	public int getSupplier_id() {
		return supplier_id;
	}

	public void setSupplier_id(int supplier_id) {
		this.supplier_id = supplier_id;
	}

	public String getSupplier_name() {
		return supplier_name;
	}

	public void setSupplier_name(String supplier_name) {
		this.supplier_name = supplier_name;
	}

	public String getSupplier_item_name() {
		return supplier_item_name;
	}

	public void setSupplier_item_name(String supplier_item_name) {
		this.supplier_item_name = supplier_item_name;
	}

	@Override
	public String toString() {
		return "supplier [supplier_id=" + supplier_id + ", supplier_name=" + supplier_name + ", supplier_item_code="
				+ supplier_item_name + "]";
	}

	public Vector ConvertVector() {
		Vector s = new Vector<>();
		s.add(supplier_id);
		s.add(supplier_name);
		s.add(supplier_item_name);

		return s;
	}

}
