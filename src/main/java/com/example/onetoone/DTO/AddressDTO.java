package com.example.onetoone.DTO;

import com.example.onetoone.Model.Teacher;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AddressDTO {

    //area , street , buildingNumber ( Add all required validation )

    @Id
    private Integer teacher_id;

    @NotEmpty(message = "area should not be null")
    @Column(columnDefinition = "varchar(20) not null")
    private String area;

    @NotEmpty(message = "street should not be null")
    @Column(columnDefinition = "varchar(20) not null")
    private String street;

    @NotNull(message = "buildingNumber should not be null")
    @Column(columnDefinition = "int not null")
    private Integer buildingNumber;


    @OneToOne
    @MapsId
    @JsonIgnore
    private Teacher teacher;

}
