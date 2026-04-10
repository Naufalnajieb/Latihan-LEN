package camera_service.repository;

import camera_service.entity.Camera;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// Spring otomatis buatkan implementasinya — kamu tidak perlu tulis SQL manual
public interface CameraRepository extends JpaRepository<Camera, Long> {

    // Spring otomatis generate query dari nama method ini
    Optional<Camera> findByCameraId(String cameraId);
}