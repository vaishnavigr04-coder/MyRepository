package org.example.JDBC.JPA;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "Countries")

public class Countries {

    @Id int id;
    @Column String name;
    @Column String Continent;

    protected Countries() {}

    public Countries(int id,String name,String Continent){
        this.id = id;
        this.name = name;
        this.Continent = Continent;
    }
    public String getName(){return name;}

    public String getContinent() {return Continent;}

    public int getID(){return id;}

    public void setName(String New_name){this.name = New_name;}

    public void setContinent(String new_Continent){this.Continent = new_Continent;}
}
