package com.example.expensetracker.entity;

import jakarta.persistence.*;
import lombok.Data; // Lombok generates getters/setters automatically

@Entity
@Data
@Table(name = "expenses")
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 5. Auto-increment ID (1, 2, 3...)
    private Long id;

    private String title;
    private String category;
    private Double amount;
}