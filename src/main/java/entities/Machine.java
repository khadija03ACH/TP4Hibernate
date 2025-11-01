package entities;

import javax.persistence.*;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import java.util.Date;

@Entity
@NamedQueries(value = {
        @NamedQuery(
                name = "Machine.findBetweenDate",
                query = "SELECT m FROM Machine m WHERE m.dateAchat BETWEEN :d1 AND :d2"
        )
})
public class Machine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String reference;
    private double prix;

    @Temporal(TemporalType.DATE)
    private Date dateAchat;

    @ManyToOne
    private Salle salle;

    public Machine() {
    }

    // 🔽 Vérifie que tu as bien CE constructeur :
    public Machine(String reference, double prix, Date dateAchat, Salle salle) {
        this.reference = reference;
        this.prix = prix;
        this.dateAchat = dateAchat;
        this.salle = salle;
    }

    // Getters & setters
    public Long getId() { return id; }
    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }
    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }
    public Date getDateAchat() { return dateAchat; }
    public void setDateAchat(Date dateAchat) { this.dateAchat = dateAchat; }
    public Salle getSalle() { return salle; }
    public void setSalle(Salle salle) { this.salle = salle; }

    @Override
    public String toString() {
        return "Machine{" +
                "id=" + id +
                ", reference='" + reference + '\'' +
                ", prix=" + prix +
                ", dateAchat=" + dateAchat +
                ", salle=" + (salle != null ? salle.getNom() : "null") +
                '}';
    }
}
