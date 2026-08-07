package net.elhaddouchi.MangementClient.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity(name = "commandes")
public class commande {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

}
