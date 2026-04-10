package camera_service.controller;

import camera_service.entity.Camera;
import camera_service.service.CameraService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cameras")
@RequiredArgsConstructor
public class CameraController {

    private final CameraService cameraService;

    // GET /api/cameras → ambil semua kamera
    @GetMapping
    public ResponseEntity<List<Camera>> getAllCameras() {
        return ResponseEntity.ok(cameraService.getAllCameras());
    }

    // GET /api/cameras/{id} → ambil satu kamera
    @GetMapping("/{cameraId}")
    public ResponseEntity<Camera> getCamera(@PathVariable String cameraId) {
        return ResponseEntity.ok(cameraService.getCameraById(cameraId));
    }

    // POST /api/cameras → tambah kamera baru
    @PostMapping
    public ResponseEntity<Camera> addCamera(@RequestBody Camera camera) {
        return ResponseEntity.ok(cameraService.addCamera(camera));
    }

    // PATCH /api/cameras/{id}/activate → aktifkan kamera
    @PatchMapping("/{cameraId}/activate")
    public ResponseEntity<Camera> activate(@PathVariable String cameraId) {
        return ResponseEntity.ok(cameraService.activateCamera(cameraId));
    }

    // PATCH /api/cameras/{id}/deactivate → nonaktifkan kamera
    @PatchMapping("/{cameraId}/deactivate")
    public ResponseEntity<Camera> deactivate(@PathVariable String cameraId) {
        return ResponseEntity.ok(cameraService.deactivateCamera(cameraId));
    }
}
