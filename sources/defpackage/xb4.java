package defpackage;

import android.os.SystemClock;
public final class xb4 implements hq4 {
    @Override
    public final void a() {
        bc4.b = SystemClock.elapsedRealtime();
    }

    @Override
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = bc4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            bc4.c = elapsedRealtime;
        }
        bc4.b = 0L;
    }
}
