package defpackage;

import android.os.SystemClock;
public final class zx5 {
    public final int a;
    public final py5 b;

    public zx5(py5 py5Var, int i) {
        this.b = py5Var;
        this.a = i;
    }

    public final void a(dl4 dl4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = dl4Var.S;
        if (j3 != 0 && j3 >= elapsedRealtime - 100 && j != j2) {
            return;
        }
        dl4Var.S = elapsedRealtime;
        final int i = this.a;
        cm.f3(new Runnable() {
            @Override
            public final void run() {
                v18.f(i).k(v18.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
            }
        });
    }
}
