package defpackage;

import android.os.SystemClock;
public abstract class yqd {
    public static final kqd a;

    static {
        kqd kqdVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            kqdVar = new kqd((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            kqdVar = new kqd((byte) 1);
        }
        a = kqdVar;
    }
}
