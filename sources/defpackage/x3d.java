package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class x3d implements vmc {
    public final byte a;
    public final b4d b;
    public final u11 c;
    public final c d;

    public x3d(b4d b4dVar, u11 u11Var, c cVar, byte b) {
        this.a = b;
        this.b = b4dVar;
        this.c = u11Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        u11 u11Var = this.c;
        b4d b4dVar = this.b;
        switch (b) {
            case 0:
                b95 b95Var = (b95) obj;
                String str2 = (String) obj2;
                u11Var.c(false);
                if (b95Var == null) {
                    m41 b0 = m41.b0(b4dVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                i4d i4dVar = new i4d();
                i4dVar.h = true;
                ArrayList arrayList = i4dVar.a;
                arrayList.clear();
                if (!b95Var.d()) {
                    arrayList.addAll(b95Var.f());
                }
                i4dVar.b0();
                i4dVar.f = new kwc(b4dVar, cVar, (byte) 21);
                b4dVar.presentFragment(i4dVar);
                return;
            default:
                y85 y85Var = (y85) obj;
                String str3 = (String) obj2;
                u11Var.c(false);
                if (y85Var == null) {
                    m41 b02 = m41.b0(b4dVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (b4dVar.f) {
                    y85Var.close();
                    return;
                } else {
                    b4dVar.e.add(y85Var);
                    i4d i4dVar2 = new i4d();
                    b95 b95Var2 = y85Var.b;
                    ArrayList arrayList2 = i4dVar2.a;
                    arrayList2.clear();
                    if (!b95Var2.d()) {
                        arrayList2.addAll(b95Var2.f());
                    }
                    i4dVar2.b0();
                    i4dVar2.f = new f0d(b4dVar, cVar, y85Var, (byte) 9);
                    b4dVar.presentFragment(i4dVar2);
                    return;
                }
        }
    }
}
