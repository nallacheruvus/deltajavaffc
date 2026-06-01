package com.sa.cls;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.sa.recs.Person;

public class MnClsA {
	public static void main(String[] args) {
		Person per=new Person(21, "Satish", "Satish@yahoo.com");
		System.out.println(per);
		System.out.println(per.id());
		System.out.println(per.name());
		System.out.println(per.email());
		List<Person> li=new ArrayList<Person>();
		li.add(new Person(22, "Yagnesh", "yagnesh@yahoo.com"));
		li.add(new Person(23, "Yamini", "yam@yahoo.com"));
		li.add(new Person(24, "Yagnavalkya", "valkya@yahoo.com"));
		li.add(new Person(25, "Yatish", "yatish@yahoo.com"));
		li.add(new Person(26, "Yami", "yami@yahoo.com"));
		System.out.println(Arrays.deepToString(li.toArray()));
	}
}
