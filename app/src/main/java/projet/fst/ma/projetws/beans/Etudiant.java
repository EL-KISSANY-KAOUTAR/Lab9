package projet.fst.ma.projetws.beans;

import com.google.gson.annotations.SerializedName;

public class Etudiant {
    @SerializedName("id")
    private int identifffiant;
    
    @SerializedName("nom")
    private String nomm;
    
    @SerializedName("prenom")
    private String prenommm;
    
    @SerializedName("ville")
    private String villeee;
    
    @SerializedName("sexe")
    private String sexe;

    public Etudiant() {}

    public Etudiant(int id, String nom, String prenom, String ville, String sexe) {
        this.identifffiant = id;
        this.nomm = nom;
        this.prenommm = prenom;
        this.villeee = ville;
        this.sexe = sexe;
    }

    public int getId() { return identifffiant; }
    public void setId(int id) { this.identifffiant = id; }
    public String getNom() { return nomm; }
    public void setNom(String nom) { this.nomm = nom; }
    public String getPrenom() { return prenommm; }
    public void setPrenom(String prenom) { this.prenommm = prenom; }
    public String getVille() { return villeee; }
    public void setVille(String ville) { this.villeee = ville; }
    public String getSexe() { return sexe; }
    public void setSexe(String sexeee) { this.sexe = sexeee; }

    @Override
    public String toString() {
        return "Etudiant{" +
                "id=" + identifffiant +
                ", nom='" + nomm + '\'' +
                ", prenom='" + prenommm + '\'' +
                ", ville='" + villeee + '\'' +
                ", sexe='" + sexe + '\'' +
                '}';
    }
}
