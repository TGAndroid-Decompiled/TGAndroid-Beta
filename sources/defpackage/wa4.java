package defpackage;

import android.os.SystemClock;
public final class wa4 implements gp4 {
    @Override
    public final void a() {
        ab4.b = SystemClock.elapsedRealtime();
    }

    @Override
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = ab4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            ab4.c = elapsedRealtime;
        }
        ab4.b = 0L;
    }
}
