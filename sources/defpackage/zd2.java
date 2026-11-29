package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.TLRPC;
public final class zd2 implements Runnable {
    public final be2 a;

    public zd2(be2 be2Var) {
        this.a = be2Var;
    }

    @Override
    public final void run() {
        int i;
        be2 be2Var = this.a;
        zj6 zj6Var = be2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < zj6Var.m()) {
            long j = zj6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) zj6Var.f(j)).lastSpeakTime >= 500) {
                zj6Var.l(j);
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                k5 k5Var = be2Var.C;
                String str = null;
                if (i3 > 0) {
                    TLRPC.User Y1 = ye7.t1(k5Var.a).Y1(Long.valueOf(j));
                    StringBuilder o = um8.o(j, "remove from speaking ", " ");
                    if (Y1 != null) {
                        str = Y1.first_name;
                    }
                    ht2.x(o, str, "GroupCall");
                    i = i2;
                } else {
                    i = i2;
                    TLRPC.Chat N0 = ye7.t1(k5Var.a).N0(Long.valueOf(-j));
                    StringBuilder o2 = um8.o(j, "remove from speaking ", " ");
                    if (N0 != null) {
                        str = N0.title;
                    }
                    ht2.x(o2, str, "GroupCall");
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (zj6Var.m() > 0) {
            hm.d3(be2Var.Q, 550L);
        }
        if (z) {
            op7.f(be2Var.C.a).k(op7.x2, Long.valueOf(be2Var.c), Long.valueOf(be2Var.b.id), Boolean.FALSE);
        }
    }
}
