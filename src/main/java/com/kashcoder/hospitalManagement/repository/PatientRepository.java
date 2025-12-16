package com.kashcoder.hospitalManagement.repository;

import com.kashcoder.hospitalManagement.entities.Patient;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
// @Repository is optional here because Spring Data JPA automatically creates
// a bean for interfaces that extend JpaRepository.
public interface PatientRepository extends JpaRepository<Patient, Long> {

    // -------------------- Derived Query Methods --------------------
    // Spring Data JPA automatically creates the query based on method name.
    // This will generate: SELECT p FROM Patient p WHERE p.firstName = :firstName
    Patient findByFirstName(String firstName);


    // -------------------- JPQL Query Example --------------------
    // JPQL = Java Persistence Query Language
    // - Works on ENTITY and ENTITY FIELDS (not table or column names)
    // - "Patient" is the Entity class name, NOT the table name.
    // - "p.lastName" refers to the entity field, not DB column.
    //
    // This JPQL generates:
    // SELECT * FROM patient WHERE last_name = ?
    //
    // But written using Entity fields, not table columns.
    @Query("SELECT p FROM Patient p WHERE p.lastName = :lastName")
    Patient findByLastNameJPQL(@Param("lastName") String lastName);

    // -------------------- JPQL LIKE Query --------------------
// This JPQL query searches patients whose first name contains a specific text.
// Example: searching "ra" will match "Ravi", "Sarfraz", "Pranav", etc.
// Uses entity field "firstName".
    @Query("SELECT p FROM Patient p WHERE p.firstName LIKE %:text%")
    List<Patient> searchByFirstNameJPQL(@Param("text") String text);

    // -------------------- JPQL ORDER BY Query --------------------
// Fetch all patients in ascending order of age.
// Works on entity field "age".
    @Query("SELECT p FROM Patient p ORDER BY p.id ASC")
    List<Patient> findAllOrderByAgeJPQL();

    // -------------------- JPQL WITH MULTIPLE CONDITIONS --------------------
// Fetch patient using both firstName AND lastName.
// Works on entity fields.
    @Query("SELECT p FROM Patient p WHERE p.firstName = :firstName AND p.lastName = :lastName")
    Patient findByFullNameJPQL(@Param("firstName") String firstName,
                               @Param("lastName") String lastName);


    // -------------------- Native SQL Query Example --------------------
    // Native queries run directly on the database.
    // - Works with actual table names and column names
    // - Useful when using DB-specific functions or complex SQL
    //
    // This native SQL generates:
    // SELECT * FROM patient WHERE last_name = ?
    @Query(value = "SELECT * FROM patient WHERE last_name = :lastName", nativeQuery = true)
    Patient findByLastNameNative(@Param("lastName") String lastName);

    // -------------------- Native SQL LIKE Query --------------------
// Uses table name 'patient' and DB column 'first_name'.
// Searches patients whose first name contains a specific value.
    @Query(value = "SELECT * FROM patient WHERE first_name LIKE %:text%", nativeQuery = true)
    List<Patient> searchByFirstNameNative(@Param("text") String text);

    // -------------------- Native SQL ORDER BY Query --------------------
// Fetch all patients ordered by age column in database table.
    @Query(value = "SELECT * FROM patient ORDER BY age ASC", nativeQuery = true)
    List<Patient> findAllOrderByAgeNative();

    // -------------------- Native SQL UPDATE Query --------------------
// This updates the patient's phone_number based on the patient id.
// Requires @Modifying and @Transactional because it changes data.
    @Modifying
    @Transactional
    @Query(value = "UPDATE patient SET phone_number = :phone WHERE id = :id", nativeQuery = true)
    int updatePhoneNumber(@Param("phone") String phone, @Param("id") Long id);

    // -------------------- Native SQL DELETE Query --------------------
// Deletes a patient record based on ID from the database.
// Requires @Modifying and @Transactional.
    @Modifying
    @Transactional
    @Query(value = "DELETE FROM patient WHERE id = :id", nativeQuery = true)
    int deleteByIdNative(@Param("id") Long id);


    // <-------------------- N+1 Query Problem Solution -------------------->
//
// This query fetches Patients along with their Appointments and
// each Appointment's Doctor in a single SQL query.
//
// Explanation:
// 1. LEFT JOIN FETCH p.appointments
//    - Fetches all appointments for each patient eagerly
//    - Prevents additional queries when accessing p.getAppointments()
//
// 2. LEFT JOIN FETCH a.doctor
//    - Fetches the doctor associated with each appointment
//    - Prevents extra queries when accessing appointment.getDoctor()
//
// 3. DISTINCT keyword
//    - Eliminates duplicate Patient records caused by joining
//      a collection (one patient can have many appointments)
//
// Result:
// - Solves the N+1 query problem by loading:
//   Patient → Appointments → Doctor
//   in a single database call
// - Patients without appointments are still included
//
// Note:
// - Pagination should NOT be used with FETCH JOIN on collections
// - Best suited for small to medium datasets
//
    @Query("SELECT DISTINCT p FROM Patient p LEFT JOIN FETCH p.appointments a LEFT JOIN FETCH a.doctor")
    List<Patient> findAllWithAppointments();

}
