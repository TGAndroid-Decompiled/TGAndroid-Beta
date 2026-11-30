package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class yvc implements zec {
    public final byte a;
    public final cwc b;
    public final m01 c;
    public final c d;

    public yvc(cwc cwcVar, m01 m01Var, c cVar, byte b) {
        this.a = b;
        this.b = cwcVar;
        this.c = m01Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        m01 m01Var = this.c;
        cwc cwcVar = this.b;
        switch (b) {
            case 0:
                z35 z35Var = (z35) obj;
                String str2 = (String) obj2;
                m01Var.c(false);
                if (z35Var == null) {
                    e31 b0 = e31.b0(cwcVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                jwc jwcVar = new jwc();
                jwcVar.h = true;
                ArrayList arrayList = jwcVar.a;
                arrayList.clear();
                if (!z35Var.d()) {
                    arrayList.addAll(z35Var.f());
                }
                jwcVar.Y();
                jwcVar.f = new fmc(cwcVar, cVar, (byte) 27);
                cwcVar.presentFragment(jwcVar);
                return;
            default:
                w35 w35Var = (w35) obj;
                String str3 = (String) obj2;
                m01Var.c(false);
                if (w35Var == null) {
                    e31 b02 = e31.b0(cwcVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (cwcVar.f) {
                    w35Var.close();
                    return;
                } else {
                    cwcVar.e.add(w35Var);
                    jwc jwcVar2 = new jwc();
                    z35 z35Var2 = w35Var.b;
                    ArrayList arrayList2 = jwcVar2.a;
                    arrayList2.clear();
                    if (!z35Var2.d()) {
                        arrayList2.addAll(z35Var2.f());
                    }
                    jwcVar2.Y();
                    jwcVar2.f = new avc(cwcVar, cVar, w35Var, (byte) 4);
                    cwcVar.presentFragment(jwcVar2);
                    return;
                }
        }
    }
}
