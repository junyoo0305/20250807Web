package sec02.exam03;

public class Button {
OnClickListener listener;
	
	void setOnClickListene(OnClickListener listener) {
		this.listener = listener;
	}
	
	void touch() {
		listener.onClick();
	}
	
	static interface OnClickListener {
		void onClick();
	}
}
