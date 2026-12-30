package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class myAbstractBattleship extends myAbstractSpaceship {

	private List<Weapon> weapons;

	public myAbstractBattleship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers);
		this.weapons = weapons;
	}

	public List<Weapon> getWeapon() {
		return weapons;
	}

	@Override
	public int getFirePower() {
		int firePower = super.getFirePower();
		for (Weapon weapon : weapons) {
			firePower += weapon.getFirePower();
	}
        return firePower;
}

	// The total cost of the weapons, used by the subclasses
	protected int getWeaponsCost() {
		int cost = 0;
		for (Weapon weapon : weapons) {
			cost += weapon.getAnnualMaintenanceCost();
		}
		return cost;
	}

    @Override
	public String toString() {
		return super.toString() + "\n\tWeaponArray=" + getWeapon();
	}
}