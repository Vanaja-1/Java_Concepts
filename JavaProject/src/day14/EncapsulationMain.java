package day14;

public class EncapsulationMain {

	public static void main(String[] args) {
		
		Encapsulation encap= new Encapsulation();
		
		encap.setAccno(12345678);
		encap.setAccname("Paul");
		encap.setAmount(50000);
		
		System.out.println(encap.getAccno());
		System.out.println(encap.getAccname());
		System.out.println(encap.getAmount());
		
		
	}

}
