package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class y0d implements yjc {
    public final byte a;
    public final c1d b;
    public final k11 c;
    public final c d;

    public y0d(c1d c1dVar, k11 k11Var, c cVar, byte b) {
        this.a = b;
        this.b = c1dVar;
        this.c = k11Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        k11 k11Var = this.c;
        c1d c1dVar = this.b;
        switch (b) {
            case 0:
                v65 v65Var = (v65) obj;
                String str2 = (String) obj2;
                k11Var.c(false);
                if (v65Var == null) {
                    c41 b0 = c41.b0(c1dVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                j1d j1dVar = new j1d();
                j1dVar.h = true;
                ArrayList arrayList = j1dVar.a;
                arrayList.clear();
                if (!v65Var.d()) {
                    arrayList.addAll(v65Var.f());
                }
                j1dVar.a0();
                j1dVar.f = new ixc(c1dVar, cVar, (byte) 10);
                c1dVar.presentFragment(j1dVar);
                return;
            default:
                s65 s65Var = (s65) obj;
                String str3 = (String) obj2;
                k11Var.c(false);
                if (s65Var == null) {
                    c41 b02 = c41.b0(c1dVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (c1dVar.f) {
                    s65Var.close();
                    return;
                } else {
                    c1dVar.e.add(s65Var);
                    j1d j1dVar2 = new j1d();
                    v65 v65Var2 = s65Var.b;
                    ArrayList arrayList2 = j1dVar2.a;
                    arrayList2.clear();
                    if (!v65Var2.d()) {
                        arrayList2.addAll(v65Var2.f());
                    }
                    j1dVar2.a0();
                    j1dVar2.f = new tyc(c1dVar, cVar, s65Var, (byte) 6);
                    c1dVar.presentFragment(j1dVar2);
                    return;
                }
        }
    }
}
