package com.fxkj.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;
@Data
@Entity(name = "txf_txfljbb")
public class TxfTxfljbb {

	@Id
	private Integer id;
	private String orgName;
	private BigDecimal etcDay;
	private BigDecimal totalDay;
	private LocalDateTime transDate;
}
