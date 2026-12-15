package defpackage;

import android.os.SystemClock;
import android.util.Log;
import org.telegram.tgnet.TLRPC;
public final class xe2 implements Runnable {
    public final ze2 a;

    public xe2(ze2 ze2Var) {
        this.a = ze2Var;
    }

    @Override
    public final void run() {
        int i;
        ze2 ze2Var = this.a;
        uo6 uo6Var = ze2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < uo6Var.m()) {
            long j = uo6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) uo6Var.f(j)).lastSpeakTime >= 500) {
                uo6Var.l(j);
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                k5 k5Var = ze2Var.C;
                String str = null;
                if (i3 > 0) {
                    TLRPC.User X1 = mj7.s1(k5Var.a).X1(Long.valueOf(j));
                    StringBuilder o = dt8.o(j, "remove from speaking ", " ");
                    if (X1 != null) {
                        str = X1.first_name;
                    }
                    o.append(str);
                    Log.d("GroupCall", o.toString());
                    i = i2;
                } else {
                    i = i2;
                    TLRPC.Chat M0 = mj7.s1(k5Var.a).M0(Long.valueOf(-j));
                    StringBuilder o2 = dt8.o(j, "remove from speaking ", " ");
                    if (M0 != null) {
                        str = M0.title;
                    }
                    o2.append(str);
                    Log.d("GroupCall", o2.toString());
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (uo6Var.m() > 0) {
            bm.g3(ze2Var.Q, 550L);
        }
        if (z) {
            sv7.f(ze2Var.C.a).k(sv7.z2, Long.valueOf(ze2Var.c), Long.valueOf(ze2Var.b.id), Boolean.FALSE);
        }
    }
}
