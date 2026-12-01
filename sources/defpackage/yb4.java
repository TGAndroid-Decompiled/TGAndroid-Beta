package defpackage;

import android.os.SystemClock;
public final class yb4 implements iq4 {
    @Override
    public final void a() {
        cc4.b = SystemClock.elapsedRealtime();
    }

    @Override
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = cc4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            cc4.c = elapsedRealtime;
        }
        cc4.b = 0L;
    }
}
