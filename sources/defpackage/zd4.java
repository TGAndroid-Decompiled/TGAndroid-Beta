package defpackage;

import android.os.SystemClock;
public final class zd4 implements fs4 {
    @Override
    public final void a() {
        de4.b = SystemClock.elapsedRealtime();
    }

    @Override
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = de4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            de4.c = elapsedRealtime;
        }
        de4.b = 0L;
    }
}
