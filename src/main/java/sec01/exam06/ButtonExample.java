package sec01.exam06;

public class ButtonExample {

	public static void main(String[] args) {
		Button btn = new Button();
		
		btn.setOnClickListene(new CallListener());
		btn.touch();
		
		btn.setOnClickListene(new MessageListener());
		btn.touch();
	}

}
