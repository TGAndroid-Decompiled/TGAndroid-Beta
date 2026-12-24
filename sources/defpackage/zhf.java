package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class zhf extends t43 {
    public final byte b;

    public zhf(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                jff jffVar = (jff) obj;
                eo7 c = eo7.c();
                return new vgf(c.b(), (pua) c.a(pua.class), new bgf(eo7.c().b(), jffVar), jffVar.a);
            case 1:
                eo7 c2 = eo7.c();
                return new hkf(c2.b(), (pua) c2.a(pua.class), new yjf(eo7.c().b(), (mjf) obj));
            case 2:
                eo7 c3 = eo7.c();
                return new cnf(c3.b(), (pua) c3.a(pua.class), new qmf(eo7.c().b(), (jmf) obj));
            case 3:
                eo7 c4 = eo7.c();
                Context b = eo7.c().b();
                ArrayList arrayList = new ArrayList();
                ((mvf) obj).getClass();
                Object obj2 = new Object();
                z61 z61Var = z61.e;
                iic.b(b);
                iic.a().c(z61Var);
                z61.d.contains(new m64("json"));
                arrayList.add(obj2);
                return new jwf(c4.b(), (pua) c4.a(pua.class));
            default:
                eo7 c5 = eo7.c();
                return new uxf(c5.b(), (pua) c5.a(pua.class), new pxf(eo7.c().b(), (ixf) obj));
        }
    }
}
