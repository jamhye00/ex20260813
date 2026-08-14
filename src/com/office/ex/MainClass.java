package com.office.ex;

public class MainClass {
	
	public static void main(String[] args) {
		
		// 상속(Inheritance) == 인간세계의 '상속'과 동일하다.
		// ParentsClass(부모클래스) 가 ChildClass한테 상속(속성, 기능을 상속)을 할 수 있다.
		// 자바에서는 다중 상속이 안됨 부모가 여러명이면 안됨! (c++, python은 됨)

		
//		ChildClass childClass = new ChildClass();
		ParentClass childClass = new ChildClass();
		childClass.print();
		
		ParentClass[] parentClasses = {childClass};		// 다형성
		
		
		
	}

}
