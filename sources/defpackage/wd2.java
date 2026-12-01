package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.TLRPC;
public final class wd2 implements Runnable {
    public final yd2 a;

    public wd2(yd2 yd2Var) {
        this.a = yd2Var;
    }

    @Override
    public final void run() {
        int i;
        yd2 yd2Var = this.a;
        gl6 gl6Var = yd2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < gl6Var.m()) {
            long j = gl6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) gl6Var.f(j)).lastSpeakTime >= 500) {
                gl6Var.l(j);
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                k5 k5Var = yd2Var.C;
                String str = null;
                if (i3 > 0) {
                    TLRPC.User X1 = fg7.s1(k5Var.a).X1(Long.valueOf(j));
                    StringBuilder o = yo8.o(j, "remove from speaking ", " ");
                    if (X1 != null) {
                        str = X1.first_name;
                    }
                    et2.w(o, str, "GroupCall");
                    i = i2;
                } else {
                    i = i2;
                    TLRPC.Chat M0 = fg7.s1(k5Var.a).M0(Long.valueOf(-j));
                    StringBuilder o2 = yo8.o(j, "remove from speaking ", " ");
                    if (M0 != null) {
                        str = M0.title;
                    }
                    et2.w(o2, str, "GroupCall");
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (gl6Var.m() > 0) {
            gl.e3(yd2Var.Q, 550L);
        }
        if (z) {
            nr7.f(yd2Var.C.a).k(nr7.x2, Long.valueOf(yd2Var.c), Long.valueOf(yd2Var.b.id), Boolean.FALSE);
        }
    }
}
