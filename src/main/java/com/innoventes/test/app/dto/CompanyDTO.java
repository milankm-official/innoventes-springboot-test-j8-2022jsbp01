package com.innoventes.test.app.dto;

import lombok.*;
import org.hibernate.validator.constraints.UniqueElements;

import com.innoventes.test.app.validation.EvenNumberOrZero;

import javax.validation.constraints.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class CompanyDTO {

	private Long id;

	@NotEmpty(message = "Company name cannot be empty")
	@Size(min = 5, message = "Company name must be at least 5 characters long")
	private String companyName;

	@NotEmpty(message = "Email cannot be empty")
	@Email(message = "Email should be valid")
	private String email;

	@EvenNumberOrZero
	private Integer strength;

	@Null
	private String webSiteURL;

	@Null
	@Pattern(regexp = "^[A-Za-z]{2}[0-9]{2}[E|N]$", message = "Company code format is invalid")
	@UniqueElements
	private String companyCode;
}
