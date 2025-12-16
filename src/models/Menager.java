package models;

public class Menager extends Member{

	public Menager(String code, String lastname, String firstname, int initialyear) {
		super(code, lastname, firstname, initialyear);
	}

	@Override
	public String toString() {
		return "Menager [getCode()=" + getCode() + ", getLastname()=" + getLastname() + ", getFirstname()="
				+ getFirstname() + ", getInitialyear()=" + getInitialyear() + ", toString()=" + super.toString()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + "]";
	}
	
	@Override
	public double hourCost()
	{
		return 100;
	}
	
}
