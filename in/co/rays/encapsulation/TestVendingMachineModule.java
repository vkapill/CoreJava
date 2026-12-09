package in.co.rays.encapsulation;

public class TestVendingMachineModule {

	public static void main(String[] args) {

		VendingMachineModule vm = new VendingMachineModule();

		vm.setMachineCode("04");
		vm.setMachineLocation("indore");
		vm.setAvailableProducts(51);

		System.out.println(vm.getMachineCode());
		System.out.println(vm.getMachineLocation());
		System.out.println(vm.getAvailableProducts());

	}

}
