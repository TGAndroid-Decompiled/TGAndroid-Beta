package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
public final class yo1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final a38 e;

    public yo1(rx1 rx1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = rx1Var;
        this.d = j;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        byte b = this.a;
        int i = 2131751837;
        long j = this.d;
        boolean z = this.c;
        boolean z2 = this.b;
        a38 a38Var = this.e;
        switch (b) {
            case 0:
                ((rx1) a38Var).n9(j, z2, z);
                return;
            case 1:
                is2 is2Var = (is2) a38Var;
                String M0 = qo6.M0(2131751838, null);
                if (z2) {
                    i = 2131751840;
                } else if (z) {
                    i = 2131751839;
                }
                dl.s0(is2Var, M0, qo6.M0(i, null), qo6.M0(2131745885, null), true, new cs2(is2Var, j, (byte) 0));
                return;
            case 2:
                it2 it2Var = (it2) a38Var;
                Context context = it2Var.getContext();
                krd krdVar = it2Var.K0;
                String M02 = qo6.M0(2131751838, null);
                if (z2) {
                    i = 2131751840;
                } else if (z) {
                    i = 2131751839;
                }
                df M = dl.M(context, krdVar, M02, qo6.M0(i, null), qo6.M0(2131745885, null), new hv(it2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.d(-1);
                if (textView != null) {
                    qsd.X(textView, ord.k7, null);
                    return;
                }
                return;
            default:
                kq7 kq7Var = (kq7) a38Var;
                if (z2) {
                    arrayList = kq7Var.r0;
                } else {
                    arrayList = kq7Var.q0;
                }
                if (z) {
                    if (!arrayList.contains(Long.valueOf(j))) {
                        arrayList.add(Long.valueOf(j));
                        return;
                    }
                    return;
                }
                arrayList.remove(Long.valueOf(j));
                return;
        }
    }

    public yo1(a38 a38Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = a38Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
