// File: Streamable.java
// Interface = "kontrak" - siapapun yang implement HARUS punya method ini
public interface Streamable {
    void startStream();
    void stopStream();
    boolean isStreaming();
}