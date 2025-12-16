package models;

public class Officer extends Member {

	public Officer(String code, String lastname, String firstname, int initialyear) {
		super(code, lastname, firstname, initialyear);

}

	@Override
	public String toString() {
		return "Officer [getCode()=" + getCode() + ", getLastname()=" + getLastname() + ", getFirstname()="
				+ getFirstname() + ", getInitialyear()=" + getInitialyear() + ", toString()=" + super.toString()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + "]";
	}
	
	@Override
	public double hourCost()
	{
		/*if (this.getworkingyear() > 10)
		{
			return 85;
		}
		else
		{
			return 75;
		}*/
		
		return (this.getworkingyear() > 10) ? 85 : 75;
		
	}
	
	
	
}
