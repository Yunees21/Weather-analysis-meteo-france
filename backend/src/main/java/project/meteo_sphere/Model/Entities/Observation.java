package project.meteo_sphere.Model.Entities;

import jakarta.persistence.*;
import java.math.BigDecimal;

/**
 * Represents a weather observation record.
 */
@Entity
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

    /** Default constructor */
    public Observation() {}

    //#region ================= Getters & Setters =================
    public Integer getIdObservation() { return idObservation; }
    public void setIdObservation(Integer idObservation) { this.idObservation = idObservation; }

    public BigDecimal getTM() { return TM; }
    public void setTM(BigDecimal TM) { this.TM = TM; }

    public BigDecimal getTX() { return TX; }
    public void setTX(BigDecimal TX) { this.TX = TX; }

    public BigDecimal getTN() { return TN; }
    public void setTN(BigDecimal TN) { this.TN = TN; }

    public BigDecimal getTXAB() { return TXAB; }
    public void setTXAB(BigDecimal TXAB) { this.TXAB = TXAB; }

    public BigDecimal getRR() { return RR; }
    public void setRR(BigDecimal RR) { this.RR = RR; }

    public BigDecimal getRRAB() { return RRAB; }
    public void setRRAB(BigDecimal RRAB) { this.RRAB = RRAB; }

    public BigDecimal getETP() { return ETP; }
    public void setETP(BigDecimal ETP) { this.ETP = ETP; }

    public Integer getTNAB() { return TNAB; }
    public void setTNAB(Integer TNAB) { this.TNAB = TNAB; }

    public Integer getNBJRR10() { return NBJRR10; }
    public void setNBJRR10(Integer NBJRR10) { this.NBJRR10 = NBJRR10; }

    public Integer getNBJGELEE() { return NBJGELEE; }
    public void setNBJGELEE(Integer NBJGELEE) { this.NBJGELEE = NBJGELEE; }

    public Integer getNBJTX30() { return NBJTX30; }
    public void setNBJTX30(Integer NBJTX30) { this.NBJTX30 = NBJTX30; }

    public Integer getNBJTX35() { return NBJTX35; }
    public void setNBJTX35(Integer NBJTX35) { this.NBJTX35 = NBJTX35; }

    public Integer getFXIAB() { return FXIAB; }
    public void setFXIAB(Integer FXIAB) { this.FXIAB = FXIAB; }

    public Integer getNBJFF16() { return NBJFF16; }
    public void setNBJFF16(Integer NBJFF16) { this.NBJFF16 = NBJFF16; }

    public Integer getINST() { return INST; }
    public void setINST(Integer INST) { this.INST = INST; }

    public Integer getNBSIGMA80() { return NBSIGMA80; }
    public void setNBSIGMA80(Integer NBSIGMA80) { this.NBSIGMA80 = NBSIGMA80; }

    public Integer getNBJNEIG() { return NBJNEIG; }
    public void setNBJNEIG(Integer NBJNEIG) { this.NBJNEIG = NBJNEIG; }

    public Integer getUMM() { return UMM; }
    public void setUMM(Integer UMM) { this.UMM = UMM; }

    public Integer getGLOT() { return GLOT; }
    public void setGLOT(Integer GLOT) { this.GLOT = GLOT; }

    public Integer getNBJGREL() { return NBJGREL; }
    public void setNBJGREL(Integer NBJGREL) { this.NBJGREL = NBJGREL; }

    public Integer getNBJORAG() { return NBJORAG; }
    public void setNBJORAG(Integer NBJORAG) { this.NBJORAG = NBJORAG; }

    public Integer getNBJBROU() { return NBJBROU; }
    public void setNBJBROU(Integer NBJBROU) { this.NBJBROU = NBJBROU; }

    public Station getStation() { return station; }
    public void setStation(Station station) { this.station = station; }

    public Periode getPeriode() { return periode; }
    public void setPeriode(Periode periode) { this.periode = periode; }
}
