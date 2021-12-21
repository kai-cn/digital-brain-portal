package com.fxkj.entity;


import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.Id;

@Data
@Entity(name = "section_lwsf")
public class SectionLwsf {

	@Id
	private String sectionCode;
	
	private String sectionName;
	
	private String sectionNameLwsf;
}
