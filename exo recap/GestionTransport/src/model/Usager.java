package model;

public class Usager {

    private String numeroId;
    private String nom;
    private String email;
    private int age;

    public Usager(String numeroId, String nom, String email, int age) {
        setNumeroId(numeroId);
        setNom(nom);
        setEmail(email);
        setAge(age);
    }

    public String getNumeroId() {
        return numeroId;
    }

    public void setNumeroId(String numeroId) {
        if (numeroId == null || numeroId.isEmpty()) {
            throw new IllegalArgumentException("Le numéro ID ne peut pas être vide");
        }
        this.numeroId = numeroId;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        if (nom == null || nom.trim().length() < 2) {
            throw new IllegalArgumentException("Le nom doit avoir au moins 2 caractères");
        }
        this.nom = nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email invalide");
        }
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 16) {
            throw new IllegalArgumentException("L'usager doit avoir au moins 16 ans");
        }
        this.age = age;
    }

    @Override
    public String toString() {
        return "ID : " + numeroId
                + " | Nom : " + nom
                + " | Email : " + email
                + " | Age : " + age;
    }
}