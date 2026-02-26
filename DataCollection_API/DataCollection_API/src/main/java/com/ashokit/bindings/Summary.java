package com.ashokit.bindings;

import java.util.List;

import lombok.Data;

@Data
public class Summary {
private Income income;
private Education education;
private List<Child> child;
private String planName;
}
