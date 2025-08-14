package com.wisk.entities;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Entity
@Table(name="wisk5-5_dist_detiails")
public class DistributionDetail {
    @Id @GeneratedValue
    private Long id;

    @ManyToOne
    @JoinColumn(name = "distribution_id")
    private Distribution distribution;

    @ManyToOne
    @JoinColumn(name = "well_id")
    private Well well;


    private int quantity; // quantity sent to this well
}
