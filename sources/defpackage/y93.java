package defpackage;

import android.os.SystemClock;
import java.util.LinkedHashMap;
public abstract class y93 {
    public static final LinkedHashMap a = new LinkedHashMap();

    static {
        SystemClock.elapsedRealtime();
    }

    public static synchronized void a(boolean z, boolean z2) {
        synchronized (y93.class) {
            b();
        }
    }

    public static synchronized void b() {
        synchronized (y93.class) {
        }
    }

    public static synchronized void c() {
        synchronized (y93.class) {
            b();
        }
    }

    public static synchronized void d() {
        synchronized (y93.class) {
            a.clear();
            SystemClock.elapsedRealtime();
        }
    }
}
