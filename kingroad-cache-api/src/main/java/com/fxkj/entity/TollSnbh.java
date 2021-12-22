package com.fxkj.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Data
@Entity(name = "toll_snbh")
public class TollSnbh {
	
	@Id
	private String stateCode;
	
	private String stationCode;
	
	private String stationName;
}
