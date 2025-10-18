package com.example.demo.repositories;

import com.example.demo.entities.Device;
import com.example.demo.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface DeviceRepository extends JpaRepository<Device, UUID> {

    /**
     * Example: JPA generate query by existing field
     */
    List<Device> findByName(String name);
    List<Device> findAll();
    Device save(Device device);

    /**
     * Example: Custom query
     */
    /* @Query(value = "SELECT p " +
            "FROM User u " +
            "WHERE u.name = :name " +
            "AND u.age >= 60  ")
    Optional<User> findSeniorsByName(@Param("name") String name);*/

}
