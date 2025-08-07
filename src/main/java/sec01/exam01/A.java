package sec01.exam01;

class Parent {
	void method() {}

	void method1() {
		// TODO Auto-generated method stub
		
	}
}
//	class Child  extends Parent {}

public class A {
//	Parent ff = new Parent();
	Parent field = new Parent() {
		int childField;
		void childMethod() {}
		@Override
		void method1() {
			childField = 100;
			childMethod();
		}
		
	};
	Parent field2 = new Parent() {};
	
	void method() {
		field.method1();
		
		Parent field3 = new Parent() {};
	
		method2(new Parent() {});
	}
	
	void method2(Parent parent) {}
}
