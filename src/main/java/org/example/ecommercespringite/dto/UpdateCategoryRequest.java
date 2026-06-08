package org.example.ecommercespringite.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateCategoryRequest {
    private String name;
    private String icon;
    private String description;
}
