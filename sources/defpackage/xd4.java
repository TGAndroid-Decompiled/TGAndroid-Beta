package defpackage;

import android.os.SystemClock;
public final class xd4 implements ds4 {
    @Override
    public final void a() {
        be4.b = SystemClock.elapsedRealtime();
    }

    @Override
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = be4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            be4.c = elapsedRealtime;
        }
        be4.b = 0L;
    }
}
