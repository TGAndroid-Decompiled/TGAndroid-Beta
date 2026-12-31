package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class vw5 implements Runnable {
    public final byte a;
    public final b32 b;
    public final String c;

    public vw5(b32 b32Var, String str, byte b) {
        this.a = b;
        this.b = b32Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        int i;
        String K;
        String str;
        char c;
        ?? r3 = 0;
        switch (this.a) {
            case 0:
                b32 b32Var = this.b;
                String str2 = this.c;
                b32Var.getClass();
                pm.h3(new vw5(b32Var, str2, (byte) 1));
                return;
            case 1:
                b32 b32Var2 = this.b;
                String str3 = this.c;
                sz9 sz9Var = (sz9) b32Var2.h;
                et3 et3Var = ((zw5) b32Var2.r).f2;
                if (et3Var != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (et3Var != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sz9Var.g(str3, true, z, true, z2, 0L, false, 0, 0);
                tq3 tq3Var = Utilities.g;
                vw5 vw5Var = new vw5(b32Var2, str3, (byte) 2);
                b32Var2.n = vw5Var;
                tq3Var.b(vw5Var);
                return;
            default:
                b32 b32Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = ((zw5) b32Var3.r).X1;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    pm.h3(new vv5(b32Var3, new ArrayList(), new ArrayList(), (byte) 4));
                    return;
                }
                String S0 = rf6.D0().S0(lowerCase, true, false);
                S0 = (lowerCase.equals(S0) || S0.length() == 0) ? null : null;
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
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    TLObject tLObject = (TLObject) arrayList.get(i3);
                    boolean z3 = tLObject instanceof s8d;
                    if (z3) {
                        s8d s8dVar = (s8d) tLObject;
                        str = uv2.m(r3, s8dVar.first_name, s8dVar.last_name).toLowerCase();
                        K = iif.p(s8dVar);
                    } else {
                        iqb iqbVar = (iqb) tLObject;
                        String str5 = iqbVar.title;
                        K = gd2.K(r3, iqbVar);
                        str = str5;
                    }
                    String S02 = rf6.D0().S0(str, true, r3);
                    if (str.equals(S02)) {
                        S02 = null;
                    }
                    char c2 = r3;
                    int i4 = r3;
                    while (true) {
                        if (i4 < i2) {
                            String str6 = strArr[i4];
                            if (!str.startsWith(str6) && !dd8.t(" ", str6, str) && (S02 == null || (!S02.startsWith(str6) && !dd8.t(" ", str6, S02)))) {
                                if (K != null && K.startsWith(str6)) {
                                    c = 2;
                                } else {
                                    c = c2;
                                }
                            } else {
                                c = 1;
                            }
                            if (c != 0) {
                                if (c == 1) {
                                    if (z3) {
                                        s8d s8dVar2 = (s8d) tLObject;
                                        arrayList3.add(pm.s0(s8dVar2.first_name, s8dVar2.last_name, str6));
                                    } else {
                                        arrayList3.add(pm.s0(((iqb) tLObject).title, null, str6));
                                    }
                                } else {
                                    arrayList3.add(pm.s0(c50.i("@", K), null, "@" + str6));
                                }
                                arrayList2.add(tLObject);
                            } else {
                                c2 = c;
                                i4++;
                            }
                        }
                    }
                    i3++;
                    r3 = 0;
                }
                pm.h3(new vv5(b32Var3, arrayList2, arrayList3, (byte) 4));
                return;
        }
    }
}
