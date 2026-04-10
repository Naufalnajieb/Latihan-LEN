// File: Camera.java — Child class
// Camera implement interface Streamable
public class Camera extends Sensor implements Streamable {

    private int resolution;
    private boolean streaming = false;

    public Camera(String id, String location, int resolution) {
        super(id, location);
        this.resolution = resolution;
    }

    @Override
    public String getType() { return "CAMERA"; }

    // Implementasi dari interface Streamable
    @Override
    public void startStream() {
        this.streaming = true;
        System.out.println("Camera " + id + " mulai streaming.");
    }

    @Override
    public void stopStream() {
        this.streaming = false;
        System.out.println("Camera " + id + " berhenti streaming.");
    }

    @Override
    public boolean isStreaming() { return streaming; }
}