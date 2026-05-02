package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;

/**
 * ClientDemo — demonstrates Hibernate CRUD operations on Vehicle entity.
 *
 *  Operation I  : Insert a new Vehicle record into the database.
 *  Operation II : Update fields (Name / Status) of a Vehicle by ID.
 *
 * Package  : com.klef.fsad.exam
 * Database : fsadendexam
 */
public class ClientDemo {

    // ================================================================
    // Shared SessionFactory (heavyweight — built once per application)
    // ================================================================
    private static SessionFactory sessionFactory;

    /**
     * Builds and returns the singleton SessionFactory.
     * Reads configuration from src/main/resources/hibernate.cfg.xml
     */
    private static SessionFactory getSessionFactory() {
        if (sessionFactory == null || sessionFactory.isClosed()) {
            sessionFactory = new Configuration()
                    .configure("hibernate.cfg.xml")   // loads the XML config
                    .addAnnotatedClass(Vehicle.class)  // registers the entity
                    .buildSessionFactory();
        }
        return sessionFactory;
    }

    // ================================================================
    // Operation I — Insert a new Vehicle record
    // ================================================================
    /**
     * Persists a new {@link Vehicle} object to the database.
     *
     * @param vehicle the Vehicle object to insert
     * @return the auto-generated ID assigned by the database
     */
    public static int insertVehicle(Vehicle vehicle) {
        Session session = getSessionFactory().openSession();
        Transaction tx  = null;
        int generatedId = -1;

        try {
            tx = session.beginTransaction();

            // save() inserts the record and returns the generated PK
            generatedId = (int) session.save(vehicle);

            tx.commit();
            System.out.println("\n✔ [INSERT] Vehicle saved successfully with ID = " + generatedId);
            System.out.println(vehicle);

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("✘ [INSERT] Failed to save vehicle: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }

        return generatedId;
    }

    // ================================================================
    // Operation II — Update Name and/or Status by ID
    // ================================================================
    /**
     * Updates the Name and Status of an existing {@link Vehicle} identified by ID.
     *
     * @param vehicleId ID of the vehicle to update
     * @param newName   new vehicle name  (pass null to keep existing value)
     * @param newStatus new status string  (pass null to keep existing value)
     */
    public static void updateVehicle(int vehicleId, String newName, String newStatus) {
        Session session = getSessionFactory().openSession();
        Transaction tx  = null;

        try {
            tx = session.beginTransaction();

            // Fetch the persistent object by primary key
            Vehicle vehicle = session.get(Vehicle.class, vehicleId);

            if (vehicle == null) {
                System.out.println("✘ [UPDATE] No vehicle found with ID = " + vehicleId);
                tx.rollback();
                return;
            }

            System.out.println("\n  [UPDATE] Current record before update:" + vehicle);

            // Apply updates only when a non-null value is supplied
            if (newName != null && !newName.isEmpty()) {
                vehicle.setName(newName);
            }
            if (newStatus != null && !newStatus.isEmpty()) {
                vehicle.setStatus(newStatus);
            }

            // update() syncs the persistent object changes to the DB
            session.update(vehicle);
            tx.commit();

            System.out.println("\n✔ [UPDATE] Vehicle updated successfully!");
            System.out.println("  Updated Name   : " + vehicle.getName());
            System.out.println("  Updated Status : " + vehicle.getStatus());
            System.out.println(vehicle);

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("✘ [UPDATE] Failed to update vehicle: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // ================================================================
    // Helper — fetch and print a Vehicle by ID
    // ================================================================
    public static void displayVehicleById(int vehicleId) {
        Session session = getSessionFactory().openSession();
        try {
            Vehicle v = session.get(Vehicle.class, vehicleId);
            if (v != null) {
                System.out.println("\n[FETCH] Vehicle with ID " + vehicleId + ":" + v);
            } else {
                System.out.println("[FETCH] No vehicle found with ID = " + vehicleId);
            }
        } finally {
            session.close();
        }
    }

    // ================================================================
    // main — entry point demonstrating both operations
    // ================================================================
    public static void main(String[] args) {

        System.out.println("=================================================");
        System.out.println("  FSAD End Exam — Hibernate Vehicle Operations   ");
        System.out.println("  Database : fsadendexam                         ");
        System.out.println("=================================================");

        // ── Operation I: INSERT ──────────────────────────────────────
        System.out.println("\n──────────────────────────────────────────────");
        System.out.println("  Operation I : Inserting a new Vehicle record ");
        System.out.println("──────────────────────────────────────────────");

        Vehicle vehicle1 = new Vehicle(
                "Swift Zxi",                          // name
                "Compact hatchback with sunroof",     // description
                LocalDate.of(2024, 3, 15),            // registration date
                "Active",                             // status
                "Car",                                // vehicle type
                "Maruti Suzuki",                      // brand
                "Swift",                              // model
                "Red",                                // color
                "Petrol",                             // fuel type
                5,                                    // seating capacity
                850000.00,                            // price
                "AP09AB1234"                          // registration number
        );

        int insertedId = insertVehicle(vehicle1);

        // Insert a second vehicle to demonstrate multiple records
        Vehicle vehicle2 = new Vehicle(
                "Nexon EV Max",
                "Electric SUV with long range battery",
                LocalDate.of(2024, 6, 1),
                "Active",
                "SUV",
                "Tata Motors",
                "Nexon EV",
                "Blue",
                "Electric",
                5,
                1850000.00,
                "AP09CD5678"
        );

        int insertedId2 = insertVehicle(vehicle2);

        // ── Operation II: UPDATE ─────────────────────────────────────
        System.out.println("\n──────────────────────────────────────────────");
        System.out.println("  Operation II : Updating Vehicle by ID        ");
        System.out.println("──────────────────────────────────────────────");

        if (insertedId > 0) {
            // Update Name and Status of the first inserted vehicle
            updateVehicle(insertedId, "Swift ZXI+", "Under Maintenance");
        }

        if (insertedId2 > 0) {
            // Update only Status (pass null for name to keep it unchanged)
            updateVehicle(insertedId2, null, "Inactive");
        }

        // ── Final display ────────────────────────────────────────────
        System.out.println("\n──────────────────────────────────────────────");
        System.out.println("  Final State of Records                       ");
        System.out.println("──────────────────────────────────────────────");
        displayVehicleById(insertedId);
        displayVehicleById(insertedId2);

        // ── Cleanup ──────────────────────────────────────────────────
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
        }

        System.out.println("\n=================================================");
        System.out.println("  All operations completed successfully!         ");
        System.out.println("=================================================");
    }
}
