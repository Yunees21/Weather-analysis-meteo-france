package project.meteo_sphere.model.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

/**
 * Represents a weather observation record.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "OBSERVATION")

public class Observation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_observation")
    private Integer idObservation;

    @Column(name = "tm") private BigDecimal TM;
    @Column(name = "tx") private BigDecimal TX;
    @Column(name = "tn") private BigDecimal TN;
    @Column(name = "txab") private BigDecimal TXAB;
    @Column(name = "rr") private BigDecimal RR;
    @Column(name = "rrab") private BigDecimal RRAB;
    @Column(name = "etp") private BigDecimal ETP;

    @Column(name = "tnab") private Integer TNAB;
    @Column(name = "nbjrr10") private Integer NBJRR10;
    @Column(name = "nbjgelee") private Integer NBJGELEE;
    @Column(name = "nbjtx30") private Integer NBJTX30;
    @Column(name = "nbjtx35") private Integer NBJTX35;
    @Column(name = "fxiab") private Integer FXIAB;
    @Column(name = "nbjff16") private Integer NBJFF16;
    @Column(name = "inst") private Integer INST;
    @Column(name = "nbsigma80") private Integer NBSIGMA80;
    @Column(name = "nbjneig") private Integer NBJNEIG;
    @Column(name = "umm") private Integer UMM;
    @Column(name = "glot") private Integer GLOT;
    @Column(name = "nbjgrel") private Integer NBJGREL;
    @Column(name = "nbjorag") private Integer NBJORAG;
    @Column(name = "nbjbrou") private Integer NBJBROU;

    @ManyToOne
    @JoinColumn(name = "id_station", nullable = false)
    private Station station;

    @ManyToOne
    @JoinColumn(name = "id_periode")
    private Periode periode;
}
