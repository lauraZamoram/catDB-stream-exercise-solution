package com.epam.autotasks;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class CatDatabase {

    public List<String> getCatNamesByBreed(List<Cat> cats, Cat.Breed breed) {
        if (cats == null) return Collections.emptyList();
        List<String>namesByBread = cats.stream()
        .filter(cat -> cat!= null && cat.getBreed() != null && cat.getBreed()== breed)
        .map(Cat::getName)
        .collect(Collectors.toList());
        return namesByBread;
    }

    public List<Cat> filterYoungerCatsByAge(List<Cat> cats, Integer age) {
        if(cats == null) return Collections.emptyList();
        List<Cat> catsByAge = cats.stream()
        .filter(cat -> cat!=null && cat.getAge()!=null && age!=null && cat.getAge()<=age)
        .collect(Collectors.toList());

        return catsByAge;
    }

    public List<Cat> filterCatsByNamePrefix(List<Cat> cats, String prefix) {
        if(cats== null) return Collections.emptyList();
        List<Cat> catsByPrefix = cats.stream()
        .filter(cat -> cat!=null && prefix!=null && !prefix.isEmpty() && cat.getName()!=null && !cat.getName().isEmpty() && cat.getName().toLowerCase().startsWith(prefix.toLowerCase()))
        .collect(Collectors.toList());
        return catsByPrefix;
    }
}