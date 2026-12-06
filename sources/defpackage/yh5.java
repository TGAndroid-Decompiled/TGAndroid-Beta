package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class yh5 implements Runnable {
    public final byte a;
    public final ai5 b;
    public final String c;
    public final int d;

    public yh5(ai5 ai5Var, String str, int i, byte b) {
        this.a = b;
        this.b = ai5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                ai5 ai5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (ai5Var.e != null) {
                    ai5Var.e = null;
                    ul.e3(new yh5(ai5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                ai5 ai5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                ai5Var2.e = null;
                if (!se2.T(ai5Var2.x.L1) && ai5Var2.x.M1 != null) {
                    arrayList = new ArrayList(ai5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new vt6(ai5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    ai5Var2.h = false;
                }
                u2a u2aVar = ai5Var2.d;
                boolean w = se2.w(3, ai5Var2.x.L1);
                if (se2.T(ai5Var2.x.L1)) {
                    j = ai5Var2.x.L1.id;
                } else {
                    j = 0;
                }
                u2aVar.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
