package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class y1d implements zkc {
    public final byte a;
    public final c2d b;
    public final u11 c;
    public final c d;

    public y1d(c2d c2dVar, u11 u11Var, c cVar, byte b) {
        this.a = b;
        this.b = c2dVar;
        this.c = u11Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        u11 u11Var = this.c;
        c2d c2dVar = this.b;
        switch (b) {
            case 0:
                h85 h85Var = (h85) obj;
                String str2 = (String) obj2;
                u11Var.c(false);
                if (h85Var == null) {
                    m41 b0 = m41.b0(c2dVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                k2d k2dVar = new k2d();
                k2dVar.h = true;
                ArrayList arrayList = k2dVar.a;
                arrayList.clear();
                if (!h85Var.d()) {
                    arrayList.addAll(h85Var.f());
                }
                k2dVar.a0();
                k2dVar.f = new gwc(c2dVar, cVar, (byte) 20);
                c2dVar.presentFragment(k2dVar);
                return;
            default:
                e85 e85Var = (e85) obj;
                String str3 = (String) obj2;
                u11Var.c(false);
                if (e85Var == null) {
                    m41 b02 = m41.b0(c2dVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (c2dVar.f) {
                    e85Var.close();
                    return;
                } else {
                    c2dVar.e.add(e85Var);
                    k2d k2dVar2 = new k2d();
                    h85 h85Var2 = e85Var.b;
                    ArrayList arrayList2 = k2dVar2.a;
                    arrayList2.clear();
                    if (!h85Var2.d()) {
                        arrayList2.addAll(h85Var2.f());
                    }
                    k2dVar2.a0();
                    k2dVar2.f = new szc(c2dVar, cVar, e85Var, (byte) 6);
                    c2dVar.presentFragment(k2dVar2);
                    return;
                }
        }
    }
}
