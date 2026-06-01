package com.sa.cls;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import com.sa.recs.Dishes;
import com.sa.recs.Register;

import co.sa.dbs.DbTabUtil;

public class DbTesterCls {
	private static final List<Dishes> li = (new DbTabUtil()).retDish();
	public static void main(String[] args) {
		String jj="This is mia a shelter shelter";
		String[] aa=jj.split(" ");
//		String[] arra= {"aaaa","aa","a","aaa","aaaaa"};
		var pp=List.of(aa).stream().sorted((a,b)->a.length()-b.length()).skip(3)
		.toArray();
		System.out.println(pp[0]);
		
	}

	private static void methFr() {
		List<Integer> lia=IntStream.rangeClosed(1, 100).boxed().collect(Collectors.toList());
		System.out.println(lia);
		//Average
		System.out.println("_".repeat(30));
		var bb=lia.stream().collect(Collectors.averagingDouble(n->n));
		System.out.println(bb);
		System.out.println("_".repeat(30));
		var cc=lia.stream().collect(Collectors.maxBy((a,b)->a-b));
		System.out.println(cc.get());
		System.out.println("_".repeat(30));
		var cca=lia.stream().collect(Collectors.minBy((a,b)->a-b));
		System.out.println(cca.get());
	}

	private static void methFFa() {
		IntStream.rangeClosed(1, 9)
		.forEach(DbTesterCls::prnNum);
		System.out.println("_".repeat(30));
		IntStream.range(1, 9)
		.forEach(DbTesterCls::prnNum);
	}

	private static void prnNum(int a) {
		System.out.println(a);
	}
	
	private static void methFD() {	
		//list of veg dishes
		Predicate<Dishes> pred=a->a.veg()==1;
		System.out.println("List of veg dishes");
		li.stream().filter(pred).forEach(System.out::println);
		System.out.println("_".repeat(30));
		//list of non veg dishes
		System.out.println("List of non veg dishes");
		li.stream().filter(pred.negate()).forEach(System.out::println);
	}

	private static void methFb(List<Dishes> li) {
		IntStream iCals = li.stream().mapToInt(Dishes::calories);
		Stream<Integer> iStr = iCals.boxed();
		var aa = iStr.collect(Collectors.summingInt(Integer::intValue));
		System.out.println(aa);
	}

	private static void methFa(List<Dishes> li) {
		IntStream iCals = li.stream().mapToInt(Dishes::calories);
		System.out.println(iCals.sum());
	}

	private static void methE(List<Dishes> li) {
		int cals = li.stream().mapToInt(Dishes::calories).sum();
		System.out.println(cals);
	}

	private static void methD(List<Dishes> li) {
		int cals = li.stream().mapToInt(Dishes::calories).reduce(0, Integer::sum);
		System.out.println(cals);
	}

	private static void methC(List<Dishes> li) {
		var cals = li.stream().mapToDouble(Dishes::calories).sum();
		System.out.println(cals);
	}

	private static void methB() {
		List<Integer> lia = new ArrayList<>();
		List<Float> lib = new ArrayList<>();
		List<Double> lic = new ArrayList<Double>();
		lia.add(21);
		lia.add(32);
		lib.add(21.333f);
		lib.add(32.333f);
		lic.add(21.333);
		lic.add(32.3333);
		System.out.println(addNums((ArrayList<? extends Number>) lia));
		System.out.println(addNums((ArrayList<? extends Number>) lib));
		System.out.println(addNums((ArrayList<? extends Number>) lic));
	}

	private static void methA() {
		DbTabUtil u = new DbTabUtil();
		u.retRegs().stream().forEach(System.out::println);

	}

	private static Double addNums(ArrayList<? extends Number> l) {
		double sum = 0.0;
		for (Number a : l) {
			sum += a.doubleValue();
		}
		return sum;
	}
}
