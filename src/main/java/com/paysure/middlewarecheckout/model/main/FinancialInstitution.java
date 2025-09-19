package com.paysure.middlewarecheckout.model.main;

import jakarta.persistence.*;

@Entity
@Table(name = "finaicial_institutions")
public class FinancialInstitution {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private int id;

    @Column(name = "code", length = 8)
    private String code;

    @Column(name = "name", length = 128)
    private String name;
    @Column(name = "category")
    private int Category;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCategory() {
        return Category;
    }

    public void setCategory(int category) {
        Category = category;
    }
}
