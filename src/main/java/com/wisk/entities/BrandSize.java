package com.wisk.entities;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "wisk5-5_brand_sizes")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class BrandSize {
	public BrandSize(Long id) {
        this.id = id;
    }

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String size; // e.g., 750ml, 375ml

	private Double depotPrice; // Set by Admin

	private Integer packSize;

	@ManyToOne
	@JoinColumn(name = "brand_id")
	private Brand brand;

	@OneToMany(mappedBy = "brandSize", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<BarPrice> barPrices;
}
