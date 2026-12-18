package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class xof extends b63 {
    public final byte b;

    public xof(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                hmf hmfVar = (hmf) obj;
                ts7 c = ts7.c();
                return new tnf(c.b(), (r0b) c.a(r0b.class), new zmf(ts7.c().b(), hmfVar), hmfVar.a);
            case 1:
                ts7 c2 = ts7.c();
                return new grf(c2.b(), (r0b) c2.a(r0b.class), new xqf(ts7.c().b(), (kqf) obj));
            case 2:
                ts7 c3 = ts7.c();
                return new auf(c3.b(), (r0b) c3.a(r0b.class), new otf(ts7.c().b(), (htf) obj));
            case 3:
                ts7 c4 = ts7.c();
                Context b = ts7.c().b();
                ArrayList arrayList = new ArrayList();
                ((k2g) obj).getClass();
                Object obj2 = new Object();
                t71 t71Var = t71.e;
                ioc.b(b);
                ioc.a().c(t71Var);
                t71.d.contains(new k94("json"));
                arrayList.add(obj2);
                return new h3g(c4.b(), (r0b) c4.a(r0b.class));
            default:
                ts7 c5 = ts7.c();
                return new s4g(c5.b(), (r0b) c5.a(r0b.class), new n4g(ts7.c().b(), (g4g) obj));
        }
    }
}
