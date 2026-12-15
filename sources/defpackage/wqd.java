package defpackage;

import android.os.SystemClock;
public abstract class wqd {
    public static final iqd a;

    static {
        iqd iqdVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            iqdVar = new iqd((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            iqdVar = new iqd((byte) 1);
        }
        a = iqdVar;
    }
}
