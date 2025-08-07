package sec01.exam02;

public class Anonymous {

	RemotControl field = new RemotControl() {
		
		@Override
		public void turnOn() {
			System.out.println("TV를 켭니다.");
		}
		
		@Override
		public void turnOff() {
			System.out.println("TV를 끕니다.");			
		}
	};
	
	void method1() {
		RemotControl localVar = new RemotControl() {
			
			@Override
			public void turnOn() {
				System.out.println("Audio를 켭니다.");			
				
			}
			
			@Override
			public void turnOff() {
				System.out.println("Audio를 끕니다.");							
			}
		};
		localVar.turnOn();
	}
	
	void method2(RemotControl rc) {
		rc.turnOn();
	}
}
