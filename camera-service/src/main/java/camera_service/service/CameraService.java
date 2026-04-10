package camera_service.service;

import camera_service.entity.Camera;
import camera_service.repository.CameraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CameraService {

    private final CameraRepository repository;

    public List<Camera> getAllCameras() {
        return repository.findAll();
    }

    public Camera getCameraById(String cameraId) {
        return repository.findByCameraId(cameraId)
            .orElseThrow(() -> new RuntimeException("Camera tidak ditemukan: " + cameraId));
    }

    public Camera addCamera(Camera camera) {
        return repository.save(camera);
    }

    public Camera activateCamera(String cameraId) {
        Camera camera = getCameraById(cameraId);
        camera.setStatus("ACTIVE");
        return repository.save(camera);
    }

    public Camera deactivateCamera(String cameraId) {
        Camera camera = getCameraById(cameraId);
        camera.setStatus("INACTIVE");
        return repository.save(camera);
    }
}