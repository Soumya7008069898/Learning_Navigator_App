package com.crio.learning_navigator.Dtos.Request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateSubjectRequest {
    @NotBlank(message = "Subject name must not be blank")
    @JsonProperty("subjectName") 
    private String name;
}
