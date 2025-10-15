//inside abstract class there is abstarct main and normal method
package demo_abstarct;

abstract class Animal{
	public abstract void animalSound();
		public void sleep() {
			System.out.println("zzzz");
		
	}
}

 class pig_absDemo extends Animal{
	 public void animalSound() {
		 System.out.println("the pig says : weweee");
	 }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		pig_absDemo myPig=new pig_absDemo();
		myPig.sleep();
		myPig.animalSound();

	}

}
