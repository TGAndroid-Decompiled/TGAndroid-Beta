package defpackage;

import android.os.SystemClock;
public abstract class zod {
    public static final lod a;

    static {
        lod lodVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            lodVar = new lod((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            lodVar = new lod((byte) 1);
        }
        a = lodVar;
    }
}
