package in.co.rays.encapsulation;

public class TestPetAdaptationModule {

	public static void main(String[] args) {

		PetAdaptionModule pam = new PetAdaptionModule();

		pam.setPetAge(9);
		pam.setPetName("cherry");
		pam.setPetType("male");

		System.out.println(pam.getPetAge());
		System.out.println(pam.getPetName());
		System.out.println(pam.getPetType());

	}

}
