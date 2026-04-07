package com.example.tsuptonjv250825_md04_phamvanhoang.dto.response;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class FieldErrorResponse {
    private String field;
    private String message;
}
