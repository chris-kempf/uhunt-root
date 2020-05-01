package com.kempf.uhunt.model;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
  * @since Apr 30, 2020
  * @author anacharis
  */
@Data
@AllArgsConstructor
public class UHuntUser {
	private String uvaName;
	private String uhuntName;
	private int userId;
}
