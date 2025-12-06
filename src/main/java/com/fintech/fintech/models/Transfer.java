package com.fintech.fintech.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
public class Transfer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String senderAccount;
    private String senderPhone;
    private String receiverAccount;
    private String receiverPhone;
    private Double amount;
    private Date perfomedAt = new Date();

    @ManyToOne
    private User sender;
}
