package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class yj5 implements Runnable {
    public final byte a;
    public final ak5 b;
    public final String c;
    public final int d;

    public yj5(ak5 ak5Var, String str, int i, byte b) {
        this.a = b;
        this.b = ak5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                ak5 ak5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (ak5Var.e != null) {
                    ak5Var.e = null;
                    bm.f3(new yj5(ak5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                ak5 ak5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                ak5Var2.e = null;
                if (!bf2.T(ak5Var2.x.L1) && ak5Var2.x.M1 != null) {
                    arrayList = new ArrayList(ak5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new mv6(ak5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    ak5Var2.h = false;
                }
                p4a p4aVar = ak5Var2.d;
                boolean w = bf2.w(3, ak5Var2.x.L1);
                if (bf2.T(ak5Var2.x.L1)) {
                    j = ak5Var2.x.L1.id;
                } else {
                    j = 0;
                }
                p4aVar.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
