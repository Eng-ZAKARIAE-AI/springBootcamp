package net.elhaddouchi.MangementClient.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import net.elhaddouchi.MangementClient.enums.PayType;
import net.elhaddouchi.MangementClient.enums.TypeClient;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class client {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @NonNull
    private String fname;
    @NonNull
    private String lname;
    @NonNull
    private String email;
    @NonNull
    private String City;
    @NonNull
    private String Country;
    private int ref_cmd;
    @NonNull
    private TypeClient typeClient;
    @NonNull
    private PayType payType;
}
