package com.streamApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Streams {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(1,2,3,4,5);
		
		List<Integer> sorting = list.stream()
				.filter(n -> n%2 ==0)
				.map(n -> n*2)
				.collect(Collectors.toList());
			
		System.out.println(sorting);
		
	}

}
