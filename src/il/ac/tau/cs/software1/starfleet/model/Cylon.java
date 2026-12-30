package il.ac.tau.cs.software1.starfleet.model;

public class Cylon extends myAbstractCrewMember {

	private int modelNumber;

	public Cylon(String name, int age, int yearsInService, int modelNumber) {
		super(name, age, yearsInService);
		this.modelNumber = modelNumber;
	}

	public int getModelNumber() {
		return modelNumber;
	}
}