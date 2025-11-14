package com.birzu.booking_system_for_classes;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "rooms")

public class Room
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int capacity;
    private String description;
}
