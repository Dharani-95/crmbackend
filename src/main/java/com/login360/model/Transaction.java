package com.login360.model;

import com.login360.audit.Auditable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="transaction")
public class Transaction extends Auditable<String> {
	

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(targetEntity = Customers.class)
	@JoinColumn(name = "customer", referencedColumnName = "cid", nullable = false)
	private Customers customer;
    
    @Column(name = "ref_id" , nullable = false)
    private String refId;

    @Column(name = "payment_status" , nullable = false)
    private String paymentStatus;

    @Column(name = "amount",nullable = false)
    private Double amount;
    
    @Column(name = "t_date", nullable = false)
	private String tDate;
    
    @Column(name = "description")
	private String description;
    
    @Column(name = "payment_type", nullable = false)
	private String paymentType;
    
	@ManyToOne(targetEntity = Branch.class)
	@JoinColumn(name = "branch", referencedColumnName = "branch_code")
	private Branch branch;
    
}
