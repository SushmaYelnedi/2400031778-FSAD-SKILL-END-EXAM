package com.klef.fsad.exam;

import javax.persistence.*;
import java.time.LocalDate;

/**
 * Vehicle Entity Class
 * Mapped to 'vehicle' table in 'fsadendexam' database.
 *
 * Package : com.klef.fsad.exam
 * Author  : KLEF FSAD Student
 */
@Entity
@Table(name = "vehicle")
public class Vehicle {

    // ----------------------------------------------------------------
    // Primary Key — auto-generated
    // ----------------------------------------------------------------
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vehicle_id")
    private int id;

    // ----------------------------------------------------------------
    // Core Attributes
    // ----------------------------------------------------------------
    @Column(name = "vehicle_name", nullable = false, length = 100)
    private String name;

    @Column(name = "vehicle_description", length = 500)
    private String description;

    @Column(name = "registration_date")
    private LocalDate date;

    @Column(name = "vehicle_status", length = 50)
    private String status;          // e.g. Active / Inactive / Maintenance

    // ----------------------------------------------------------------
    // Additional Relevant Attributes
    // ----------------------------------------------------------------
    @Column(name = "vehicle_type", length = 50)
    private String vehicleType;     // e.g. Car / Truck / Bike / Bus

    @Column(name = "brand", length = 100)
    private String brand;           // e.g. Toyota / Honda / Ford

    @Column(name = "model", length = 100)
    private String model;           // e.g. Camry / Civic / F-150

    @Column(name = "color", length = 50)
    private String color;

    @Column(name = "fuel_type", length = 50)
    private String fuelType;        // e.g. Petrol / Diesel / Electric / Hybrid

    @Column(name = "seating_capacity")
    private int seatingCapacity;

    @Column(name = "price")
    private double price;

    @Column(name = "registration_number", unique = true, length = 50)
    private String registrationNumber;

    // ================================================================
    // Constructors
    // ================================================================

    /** Default no-arg constructor required by Hibernate */
    public Vehicle() {}

    /** Convenience constructor for inserting a new Vehicle */
    public Vehicle(String name, String description, LocalDate date, String status,
                   String vehicleType, String brand, String model,
                   String color, String fuelType, int seatingCapacity,
                   double price, String registrationNumber) {
        this.name               = name;
        this.description        = description;
        this.date               = date;
        this.status             = status;
        this.vehicleType        = vehicleType;
        this.brand              = brand;
        this.model              = model;
        this.color              = color;
        this.fuelType           = fuelType;
        this.seatingCapacity    = seatingCapacity;
        this.price              = price;
        this.registrationNumber = registrationNumber;
    }

    // ================================================================
    // Getters & Setters
    // ================================================================

    public int getId()                          { return id; }
    public void setId(int id)                   { this.id = id; }

    public String getName()                     { return name; }
    public void setName(String name)            { this.name = name; }

    public String getDescription()              { return description; }
    public void setDescription(String d)        { this.description = d; }

    public LocalDate getDate()                  { return date; }
    public void setDate(LocalDate date)         { this.date = date; }

    public String getStatus()                   { return status; }
    public void setStatus(String status)        { this.status = status; }

    public String getVehicleType()              { return vehicleType; }
    public void setVehicleType(String t)        { this.vehicleType = t; }

    public String getBrand()                    { return brand; }
    public void setBrand(String brand)          { this.brand = brand; }

    public String getModel()                    { return model; }
    public void setModel(String model)          { this.model = model; }

    public String getColor()                    { return color; }
    public void setColor(String color)          { this.color = color; }

    public String getFuelType()                 { return fuelType; }
    public void setFuelType(String fuelType)    { this.fuelType = fuelType; }

    public int getSeatingCapacity()             { return seatingCapacity; }
    public void setSeatingCapacity(int s)       { this.seatingCapacity = s; }

    public double getPrice()                    { return price; }
    public void setPrice(double price)          { this.price = price; }

    public String getRegistrationNumber()           { return registrationNumber; }
    public void setRegistrationNumber(String rn)    { this.registrationNumber = rn; }

    // ================================================================
    // toString — for console display
    // ================================================================
    @Override
    public String toString() {
        return "\n╔═══════════════════════════════════════════╗" +
               "\n  Vehicle Details" +
               "\n╠═══════════════════════════════════════════╣" +
               "\n  ID                : " + id +
               "\n  Name              : " + name +
               "\n  Description       : " + description +
               "\n  Registration Date : " + date +
               "\n  Status            : " + status +
               "\n  Vehicle Type      : " + vehicleType +
               "\n  Brand             : " + brand +
               "\n  Model             : " + model +
               "\n  Color             : " + color +
               "\n  Fuel Type         : " + fuelType +
               "\n  Seating Capacity  : " + seatingCapacity +
               "\n  Price             : ₹" + price +
               "\n  Reg. Number       : " + registrationNumber +
               "\n╚═══════════════════════════════════════════╝";
    }
}
