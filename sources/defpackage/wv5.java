package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class wv5 implements Runnable {
    public final byte a;
    public final qy2 b;
    public final String c;

    public wv5(qy2 qy2Var, String str, byte b) {
        this.a = b;
        this.b = qy2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                Utilities.g.b(new wv5(this.b, this.c, (byte) 1));
                return;
            default:
                qy2 qy2Var = this.b;
                String str = this.c;
                xv5 xv5Var = (xv5) qy2Var.c;
                String lowerCase = str.trim().toLowerCase();
                if (lowerCase.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    xv5Var.getClass();
                    pm.h3(new vv5(xv5Var, arrayList, arrayList2, (byte) 0));
                    return;
                }
                String S0 = rf6.D0().S0(lowerCase, true, false);
                S0 = (lowerCase.equals(S0) || S0.isEmpty()) ? null : null;
                if (S0 != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                int i2 = i + 1;
                String[] strArr = new String[i2];
                strArr[0] = lowerCase;
                if (S0 != null) {
                    strArr[1] = S0;
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i3 = 0; i3 < xv5Var.n.w.size(); i3++) {
                    rv2 rv2Var = (rv2) xv5Var.n.w.get(i3);
                    String lowerCase2 = uv2.m(0, rv2Var.i, rv2Var.j).toLowerCase();
                    String S02 = rf6.D0().S0(lowerCase2, true, false);
                    if (lowerCase2.equals(S02)) {
                        S02 = null;
                    }
                    int i4 = 0;
                    boolean z = false;
                    while (true) {
                        if (i4 < i2) {
                            String str2 = strArr[i4];
                            if (lowerCase2.startsWith(str2) || dd8.t(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || dd8.t(" ", str2, S02)))) {
                                z = true;
                            }
                            if (z) {
                                arrayList4.add(pm.s0(rv2Var.i, rv2Var.j, str2));
                                arrayList3.add(rv2Var);
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                pm.h3(new vv5(xv5Var, arrayList3, arrayList4, (byte) 0));
                return;
        }
    }
}
