package com.sa.cls;

public sealed class BasCls permits FirstChild,SecondChild,ThirdChild {
	public void methA() {
		System.out.println("Sealed class Method");
	}
}
