package com.kempf.uhunt.model;

import java.time.LocalDate;

import lombok.Builder;
import lombok.Data;

/**
  * @since May 4, 2020
  * @author anacharis
  */
@Data
@Builder
public class ProblemDetails {
	private int problemId;
	private String notes;
	private LocalDate dateAdded;
}
