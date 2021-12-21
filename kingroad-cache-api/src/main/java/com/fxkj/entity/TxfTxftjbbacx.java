package com.fxkj.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Data
@Entity(name = "txf_txftjbbacx")
public class TxfTxftjbbacx {

	@Id
	private Integer id;
	
	//收费站 / 路段名称
	private String orgName;
	
	//总金额
	private BigDecimal totalFee;
	
	//产出日期
	private LocalDateTime transDate;
	
	//类型 1:收费站 , 2:路段
	private String type;
}
