package in.co.rays.encapsulation;

public class TestAutomobile {

	
	public static void main(String[] args) {
		
		
		Automobile auto = new Automobile();
		
		auto.setColor("red");
		auto.setSpeed(120);
        auto.setMake("skoda");	
        
        System.out.println(auto.getColor());
        System.out.println(auto.getMake());
        System.out.println(auto.getSpeed());
	}
	
}
