package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class zj5 implements Runnable {
    public final byte a;
    public final bk5 b;
    public final String c;
    public final int d;

    public zj5(bk5 bk5Var, String str, int i, byte b) {
        this.a = b;
        this.b = bk5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                bk5 bk5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (bk5Var.e != null) {
                    bk5Var.e = null;
                    bm.f3(new zj5(bk5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                bk5 bk5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                bk5Var2.e = null;
                if (!bf2.T(bk5Var2.x.L1) && bk5Var2.x.M1 != null) {
                    arrayList = new ArrayList(bk5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new nv6(bk5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    bk5Var2.h = false;
                }
                q4a q4aVar = bk5Var2.d;
                boolean w = bf2.w(3, bk5Var2.x.L1);
                if (bf2.T(bk5Var2.x.L1)) {
                    j = bk5Var2.x.L1.id;
                } else {
                    j = 0;
                }
                q4aVar.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
