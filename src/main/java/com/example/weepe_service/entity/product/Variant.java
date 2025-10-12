package com.example.weepe_service.entity.product;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import com.example.weepe_service.entity.market.Ask;
import com.example.weepe_service.entity.market.Bid;
import com.example.weepe_service.entity.market.Sale;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "variants")
public class Variant {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "VARCHAR(36)")
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Products product;

    private String size;
    private String sku;
    private Double lowestAsk;
    private Double highestBid;
    private Double lastSalePrice;
    private Integer totalSales;
    private Integer stockQuantity;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "variant", cascade = CascadeType.ALL)
    private List<Bid> bids;

    @OneToMany(mappedBy = "variant", cascade = CascadeType.ALL)
    private List<Ask> asks;

    @OneToMany(mappedBy = "variant", cascade = CascadeType.ALL)
    private List<Sale> sales;
}
