package com.ecommerce.project.payload;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryDTO {
    @JsonProperty("categoryId")
    private Long CategoryId;

    @JsonProperty("categoryName")
    private String CategoryName;


}

