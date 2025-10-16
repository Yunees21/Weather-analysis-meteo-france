package project.meteo_sphere.Model.Entities;


import jakarta.persistence.*;

/**
 * Represents a weather observation record.
 */
@Entity
@Table(name = "OBSERVATION")
public class Observation {

    @Id
    @Column(name = "id_observation")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_observation;

    @Column(name = "TM") private Integer TM;
    @Column(name = "TX") private Integer TX;
    @Column(name = "TN") private Integer TN;
    @Column(name = "TXAB") private Integer TXAB;
    @Column(name = "TNAB") private Integer TNAB;
    @Column(name = "RR") private Integer RR;
    @Column(name = "RRAB") private Integer RRAB;
    @Column(name = "NBJRR10") private Integer NBJRR10;
    @Column(name = "NBJGELEE") private Integer NBJGELEE;
    @Column(name = "NBJTX30") private Integer NBJTX30;
    @Column(name = "NBJTX35") private Integer NBJTX35;
    @Column(name = "FXIAB") private Integer FXIAB;
    @Column(name = "NBJFF16") private Integer NBJFF16;
    @Column(name = "INST") private Integer INST;
    @Column(name = "NBSIGMA80") private Integer NBSIGMA80;
    @Column(name = "NBJNEIG") private Integer NBJNEIG;
    @Column(name = "UMM") private Integer UMM;
    @Column(name = "ETP") private Integer ETP;
    @Column(name = "GLOT") private Integer GLOT;
    @Column(name = "NBJGREL") private Integer NBJGREL;
    @Column(name = "NBJORAG") private Integer NBJORAG;
    @Column(name = "NBJBROU") private Integer NBJBROU;

    @ManyToOne
    @JoinColumn(name = "id_station", nullable = false)
    private Station station;

    @ManyToOne
    @JoinColumn(name = "id_periode")
    private Periode periode;

    /**
     * Default constructor.
     */
    public Observation() {}

    //#region ================= Getters & Setters ==============
    public Integer getIdObservation() { return id_observation; }
    public void setIdObservation(Integer id_observation) { this.id_observation = id_observation; }
    public Integer getTM() { return TM; }
    public void setTM(Integer TM) { this.TM = TM; }
    public Integer getTX() { return TX; }
    public void setTX(Integer TX) { this.TX = TX; }
    public Integer getTN() { return TN; }
    public void setTN(Integer TN) { this.TN = TN; }
    public Integer getTXAB() { return TXAB; }
    public void setTXAB(Integer TXAB) { this.TXAB = TXAB; }
    public Integer getTNAB() { return TNAB; }
    public void setTNAB(Integer TNAB) { this.TNAB = TNAB; }
    public Integer getRR() { return RR; }
    public void setRR(Integer RR) { this.RR = RR; }
    public Integer getRRAB() { return RRAB; }
    public void setRRAB(Integer RRAB) { this.RRAB = RRAB; }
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
    public Integer getETP() { return ETP; }
    public void setETP(Integer ETP) { this.ETP = ETP; }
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
    //#endregion ================= Getters & Setters ==============
}