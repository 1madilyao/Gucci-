package com.demoqa.entity;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.openqa.selenium.support.FindBy;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Employee {
    private String firstName ;
    private String lastName ;
    private int age;
    private String email;
    private int salary;
    private String department;


}
