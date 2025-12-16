package Services;

import java.util.ArrayList;

import models.Job;
import models.Member;

public class OrganizationServices {
	
	ArrayList<Job> jobs = new ArrayList<Job>();
	
	public void insert (Member member, int hours)
	{
		Job job = new Job(member, hours);
		this.jobs.add(job);
	}
	
	public void print()
	{
		for (int i = 0; i < this.jobs.size(); i++) 
		{
			System.out.println(this.jobs.get(i));
		}
	}
	
	public int totalhours()
	{
		int sum = 0;
		
		for (int i = 0; i < this.jobs.size(); i++) 
		{
			sum += this.jobs.get(i).getHours();
		}
		return sum;
	}
	
	public double totalcost()
	{
		double cost = 0;
		for (int i = 0; i < this.jobs.size(); i++) 
		{
			cost += this.jobs.get(i).getMember().hourCost() * this.jobs.get(i).getHours();
		}
		
		return cost;
	}
	

}
