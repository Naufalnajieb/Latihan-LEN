// File: Camera.java (versi Spring Boot)
package camera_service.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity                          // ini adalah tabel di database
@Table(name = "cameras")
@Data                            // Lombok: auto-generate getter, setter, toString
@NoArgsConstructor               // Lombok: auto-generate constructor kosong

public class Camera {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long dbId;           // primary key di database

    @Column(unique = true, nullable = false)
    private String cameraId;     // contoh: "CAM-001"

    private String location;
    private String status;
    private int resolution;

    // Constructor custom
    public Camera(String cameraId, String location, int resolution) {
        this.cameraId = cameraId;
        this.location = location;
        this.resolution = resolution;
        this.status = "INACTIVE";
    }
}