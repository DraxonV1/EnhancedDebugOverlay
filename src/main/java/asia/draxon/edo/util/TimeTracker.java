package asia.draxon.edo.util;

public class TimeTracker {
    private final long clientStartTime;
    private long sessionStartTime;
    private long sessionTicks;
    
    public TimeTracker() {
        this.clientStartTime = System.currentTimeMillis();
        this.sessionStartTime = System.currentTimeMillis();
        this.sessionTicks = 0;
    }
    
    public void onWorldJoin() {
        sessionStartTime = System.currentTimeMillis();
        sessionTicks = 0;
    }
    
    public void tick() {
        sessionTicks++;
    }
    
    public long getClientUptime() {
        return System.currentTimeMillis() - clientStartTime;
    }
    
    public long getSessionDuration() {
        return System.currentTimeMillis() - sessionStartTime;
    }
    
    public long getSessionTicks() {
        return sessionTicks;
    }
}
