package com.espe.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "proveedores",
        uniqueConstraints = @UniqueConstraint(columnNames = "ruc"))
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(min = 13, max = 13, message = "El RUC debe tener 13 caracteres")
    @Column(length = 13, nullable = false, unique = true)
    private String ruc;

    @NotBlank
    @Size(max = 120)
    @Column(length = 120, nullable = false)
    private String razonSocial;

    @Email
    @NotBlank
    @Size(max = 120)
    @Column(length = 120, nullable = false)
    private String email;

    @NotBlank
    @Size(max = 200)
    @Column(length = 200, nullable = false)
    private String direccion;

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getRuc() { return ruc; }
    public void setRuc(String ruc) { this.ruc = ruc; }

    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
}
