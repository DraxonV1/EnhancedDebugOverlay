package asia.draxon.edo.util;

import java.lang.management.ManagementFactory;
import com.sun.management.OperatingSystemMXBean;

public class SystemMonitor {
    private final OperatingSystemMXBean osBean;
    private double cpuUsage = 0;
    
    public SystemMonitor() {
        this.osBean = (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();
    }
    
    public void tick() {
        cpuUsage = osBean.getCpuLoad();
    }
    
    public double getCpuUsage() {
        return cpuUsage;
    }
}
