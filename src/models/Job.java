package models;

public class Job {
	
	private Member member;
	private int hours;
	public Job(Member member, int hours) {
		super();
		this.member = member;
		this.hours = hours;
	}
	
	public Member getMember() {
		return member;
	}
	public void setMember(Member member) {
		this.member = member;
	}
	public int getHours() {
		return hours;
	}
	public void setHours(int hours) {
		this.hours = hours;
	}

	@Override
	public String toString() {
		return this.member.getFirstname() + " " + this.member.getLastname() + ": " + this.hours + "H";
	}
	
	
	

}
