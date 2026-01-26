package asia.draxon.edo.util;

import java.util.ArrayDeque;
import java.util.Queue;

public class NetworkMonitor {
    private final Queue<Long> sentPackets = new ArrayDeque<>();
    private final Queue<Long> receivedPackets = new ArrayDeque<>();
    private int packetsSentPerSecond = 0;
    private int packetsReceivedPerSecond = 0;
    
    public void tick() {
        long now = System.currentTimeMillis();
        
        // Clean old entries
        sentPackets.removeIf(time -> now - time > 1000);
        receivedPackets.removeIf(time -> now - time > 1000);
        
        packetsSentPerSecond = sentPackets.size();
        packetsReceivedPerSecond = receivedPackets.size();
    }
    
    public void onPacketSent() {
        sentPackets.add(System.currentTimeMillis());
    }
    
    public void onPacketReceived() {
        receivedPackets.add(System.currentTimeMillis());
    }
    
    public int getPacketsSentPerSecond() {
        return packetsSentPerSecond;
    }
    
    public int getPacketsReceivedPerSecond() {
        return packetsReceivedPerSecond;
    }
}
