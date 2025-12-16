package models;

public abstract class Member {
	
	private String code;
	private String lastname;
	private String firstname;
	private int initialyear;
	
	public Member(String code, String lastname, String firstname, int initialyear) {
		super();
		this.code = code;
		this.lastname = lastname;
		this.firstname = firstname;
		this.initialyear = initialyear;
	}
	
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	public String getFirstname() {
		return firstname;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	public int getInitialyear() {
		return initialyear;
	}
	public void setInitialyear(int initialyear) {
		this.initialyear = initialyear;
	}

	@Override
	public String toString() {
		return "Member [code=" + code + ", lastname=" + lastname + ", firstname=" + firstname + ", initialyear="
				+ initialyear + "]";
	}
	
	abstract public double hourCost(); 
	
	public int getworkingyear()
	{
		return 2025 - this.getInitialyear();
	}
	
	
	
	

}
