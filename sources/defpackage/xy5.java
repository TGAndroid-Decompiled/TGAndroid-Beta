package defpackage;

import android.os.SystemClock;
public final class xy5 {
    public final int a;
    public final nz5 b;

    public xy5(nz5 nz5Var, int i) {
        this.b = nz5Var;
        this.a = i;
    }

    public final void a(am4 am4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = am4Var.S;
        if (j3 != 0 && j3 >= elapsedRealtime - 100 && j != j2) {
            return;
        }
        am4Var.S = elapsedRealtime;
        final int i = this.a;
        an.h3(new Runnable() {
            @Override
            public final void run() {
                e38.f(i).k(e38.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
            }
        });
    }
}
