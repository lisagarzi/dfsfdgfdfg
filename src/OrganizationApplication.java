import Services.OrganizationServices;
import enums.Classification;
import enums.Skill;
import models.Menager;
import models.Officer;
import models.Technician;

public class OrganizationApplication {

	public static void main(String[] args) {
		
		Menager menager = new Menager("123", "Polo", "Marco", 2018);
		Officer officer = new Officer("456", "Tamburo", "Arturo", 2010);
		Technician technician = new Technician("789", "Bari", "Pablo", 2014, Skill.INFORMATICO, Classification.INTERNO);
		
		OrganizationServices organizationServices = new OrganizationServices();
		organizationServices.insert(menager, 1);
		organizationServices.insert(officer, 5);
		organizationServices.insert(technician, 30);
		
		organizationServices.print();
		
		System.out.println(organizationServices.totalhours());
		System.out.println(organizationServices.totalcost());
	}

}
