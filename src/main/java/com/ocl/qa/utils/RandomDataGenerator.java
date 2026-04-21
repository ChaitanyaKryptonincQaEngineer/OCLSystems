package com.ocl.qa.utils;

import com.github.javafaker.Faker;

public class RandomDataGenerator {

	static Faker faker = new Faker();

	public String generatingRandomClientTypeName() {
		String clientTypeName = faker.company().name();
		System.out.println("Generated Client Type Name: " + clientTypeName);
		return clientTypeName;
	}

	public String generatingRandomClientTypeCode() {
		String clientTypeCode = faker.regexify("[A-Z]{6}"); // generates 6 uppercase letters
		System.out.println("Generated Client Type Code: " + clientTypeCode);
		return clientTypeCode;
	}

//	public static void main(String[] args) {
//		generatingRandomClientTypeName();
//		generatingRandomClientTypeCode();
//	}
}
