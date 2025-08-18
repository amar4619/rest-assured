package com.learning.utils.dummydatagenerator;

import java.util.HashMap;
import java.util.List;


import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.math3.random.RandomGenerator;

import net.datafaker.Faker;

public class UsingFaker {

    static Faker faker = new Faker();


    public static HashMap<String, Object> generateRandomValues(List<String> list) {
        HashMap<String, Object> hm = new HashMap<>();
        for (String val : list) {
            switch (val) {

                case "name":
                    hm.put("name", faker.name().fullName());
                    break;
                case "id":
                    hm.put("id", faker.number().digits(10));
                    break;
                case "country":
                    hm.put("name", faker.country().name());
                    break;
                case "cityName":
                    hm.put("name", faker.address().cityName());
                    break;
                case "number":
                    // hm.put("number",RandomGenerator.getRandomNuber(6));
                    break;
                default:
                    hm.put(val, RandomStringUtils.randomAlphanumeric(10));
                    break;
            }
        }
        return hm;
    }

}
