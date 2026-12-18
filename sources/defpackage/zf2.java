package defpackage;

import android.os.SystemClock;
import android.util.Log;
import org.telegram.tgnet.TLRPC;
public final class zf2 implements Runnable {
    public final bg2 a;

    public zf2(bg2 bg2Var) {
        this.a = bg2Var;
    }

    @Override
    public final void run() {
        int i;
        bg2 bg2Var = this.a;
        cu6 cu6Var = bg2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < cu6Var.m()) {
            long j = cu6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) cu6Var.f(j)).lastSpeakTime >= 500) {
                cu6Var.l(j);
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                k5 k5Var = bg2Var.C;
                String str = null;
                if (i3 > 0) {
                    TLRPC.User X1 = ep7.s1(k5Var.a).X1(Long.valueOf(j));
                    StringBuilder o = wz8.o(j, "remove from speaking ", " ");
                    if (X1 != null) {
                        str = X1.first_name;
                    }
                    o.append(str);
                    Log.d("GroupCall", o.toString());
                    i = i2;
                } else {
                    i = i2;
                    TLRPC.Chat M0 = ep7.s1(k5Var.a).M0(Long.valueOf(-j));
                    StringBuilder o2 = wz8.o(j, "remove from speaking ", " ");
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
        if (cu6Var.m() > 0) {
            cm.g3(bg2Var.Q, 550L);
        }
        if (z) {
            v18.f(bg2Var.C.a).k(v18.z2, Long.valueOf(bg2Var.c), Long.valueOf(bg2Var.b.id), Boolean.FALSE);
        }
    }
}
