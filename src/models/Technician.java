package models;

import enums.Classification;
import enums.Skill;

public class Technician extends Member {
	
	private Skill skill;
	private Classification classification;
	
	public Technician(String code, String lastname, String firstname, int initialyear, Skill skill,
			Classification classification) {
		super(code, lastname, firstname, initialyear);
		this.skill = skill;
		this.classification = classification;
	}

	public Skill getSkill() {
		return skill;
	}

	public void setSkill(Skill skill) {
		this.skill = skill;
	}

	public Classification getClassification() {
		return classification;
	}

	public void setClassification(Classification classification) {
		this.classification = classification;
	}

	@Override
	public String toString() {
		return "Technician [skill=" + skill + ", classification=" + classification + "]";
	} 
	
	@Override
	public double hourCost()
	{
		int anni = super.getworkingyear();
		if(this.getSkill().equals(Skill.INFORMATICO))
		{
			if(this.getClassification() == Classification.INTERNO)
			{
				return 50+1* anni;
			}
			
			if(this.getClassification() == Classification.ESTERNO)
			{
				return 60;
			}
		}
		else if (this.getSkill().equals(Skill.ELETTRONICO))
		{
			if(this.getClassification() == Classification.INTERNO)
			{
				return 60+1* anni;
			}
			if(this.getClassification() == Classification.ESTERNO)
			{
				return 60;
			}
		}
		
		return 0;
	}
	

}
