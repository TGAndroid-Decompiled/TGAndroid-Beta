package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class wp5 implements Runnable {
    public final byte a;
    public final yp5 b;
    public final String c;
    public final int d;

    public wp5(yp5 yp5Var, String str, int i, byte b) {
        this.a = b;
        this.b = yp5Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        long j;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                yp5 yp5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (yp5Var.e != null) {
                    yp5Var.e = null;
                    cn.g3(new wp5(yp5Var, str, i, (byte) 1));
                    return;
                }
                return;
            default:
                yp5 yp5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                yp5Var2.e = null;
                if (!fh2.T(yp5Var2.x.O1) && yp5Var2.x.P1 != null) {
                    arrayList = new ArrayList(yp5Var2.x.P1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new g27(yp5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    yp5Var2.h = false;
                }
                wca wcaVar = yp5Var2.d;
                boolean w = fh2.w(3, yp5Var2.x.O1);
                if (fh2.T(yp5Var2.x.O1)) {
                    j = yp5Var2.x.O1.id;
                } else {
                    j = 0;
                }
                wcaVar.g(str2, w, false, true, false, j, false, 2, i2);
                return;
        }
    }
}
