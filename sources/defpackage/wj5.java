package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class wj5 implements Runnable {
    public final byte a;
    public final yj5 b;
    public final String c;
    public final int d;

    public wj5(yj5 yj5Var, String str, int i, byte b) {
        this.a = b;
        this.b = yj5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                yj5 yj5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (yj5Var.e != null) {
                    yj5Var.e = null;
                    bm.f3(new wj5(yj5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                yj5 yj5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                yj5Var2.e = null;
                if (!bf2.T(yj5Var2.x.L1) && yj5Var2.x.M1 != null) {
                    arrayList = new ArrayList(yj5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new jv6(yj5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    yj5Var2.h = false;
                }
                m4a m4aVar = yj5Var2.d;
                boolean w = bf2.w(3, yj5Var2.x.L1);
                if (bf2.T(yj5Var2.x.L1)) {
                    j = yj5Var2.x.L1.id;
                } else {
                    j = 0;
                }
                m4aVar.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
